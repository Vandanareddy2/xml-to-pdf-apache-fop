package com.example.xml_to_pdf;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PdfController {
    private final PdfService pdfService;

    public PdfController(PdfService pdfService){
        this.pdfService = pdfService;
    }

    @GetMapping("/generate-pdf")
    public String generatePdf(){
        pdfService.generatePdf();
        return "PDF generated successfully";
    }
}

