package com.example.xml_to_pdf;

import org.apache.fop.apps.Fop;
import org.apache.fop.apps.FopFactory;
import org.apache.fop.apps.MimeConstants;
import org.springframework.stereotype.Service;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class PdfService {
    private static final Logger log = LoggerFactory.getLogger(PdfService.class);
    public void generatePdf(){
        log.info("Starting PDF generation");
        try{
            // Load XML file from classpath
            InputStream xmlInput =
                    getClass().getClassLoader().getResourceAsStream("input.xml");
            // Load XSL file from classpath (layout rules)
            InputStream xslInput =
                    getClass().getClassLoader().getResourceAsStream("stylesheet.xsl");
            if (xmlInput == null || xslInput == null) {
                throw new IllegalStateException("XML or XSL file not found in classpath");
            }
            log.info("XML and XSL files loaded successfully");

            // Initialize Apache FOP factory
            FopFactory fopFactory =
                    FopFactory.newInstance(new File(".").toURI());
            // Tell the printer where to write the PDF
            File outputFile = new File("src/main/resources/output.pdf");

            try(OutputStream out = new FileOutputStream(outputFile)){
                // Create transformer (XSLT Processor)
                TransformerFactory transformerFactory =
                        TransformerFactory.newInstance();

                Transformer transformer =
                        transformerFactory.newTransformer(new StreamSource(xslInput));
                // Create the printer (PDF mode)
                Fop fop = fopFactory.newFop(MimeConstants.MIME_PDF, out);
                // Connect everything and start the transformation
                Source src = new StreamSource(xmlInput);
                Result res = new SAXResult(fop.getDefaultHandler());

                transformer.transform(src, res);
            }
            log.info("PDF generated successfully at {}", outputFile.getAbsolutePath());
        }catch (Exception e) {
            log.error("Error occurred while generating PDF", e);
            throw new RuntimeException("PDF generation failed", e);
        }
    }

}
