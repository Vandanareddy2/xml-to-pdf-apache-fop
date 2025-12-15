# XML to PDF Generation using XSLT and Apache FOP

This project demonstrates how XML data can be converted into a PDF using XSLT, XSL-FO, and Apache FOP.  
It is implemented as a simple Spring Boot application to clearly show how data, layout, and rendering can be handled as separate concerns.

The focus of this project is not just generating a PDF, but understanding the transformation pipeline that makes document generation flexible and maintainable.

---

## How XML Becomes a PDF

The conversion happens through a structured pipeline rather than a direct transformation:

XML → XSLT → XSL-FO → Apache FOP → PDF

- XML contains only structured data
- XSLT transforms the data into layout instructions
- XSL-FO defines page structure and formatting
- Apache FOP renders the final PDF output

This approach works well for invoices, reports, and other document-heavy systems where layout and data change independently.

---

## Project Overview

The project is intentionally kept small and focused:

- `input.xml` holds sample invoice data
- `stylesheet.xsl` defines how the XML is transformed into a printable layout
- `PdfService` contains the XML-to-PDF transformation logic
- `PdfController` exposes a REST endpoint to trigger PDF generation

The PDF is generated at runtime and written to the resources directory.

---

## Running the Application

### Requirements
- Java 17 or higher
- Maven

### Steps
1. Clone the repository
2. Run the Spring Boot application
3. Open a browser and access:

http://localhost:8080/generate-pdf

Accessing this endpoint triggers the XML-to-PDF generation process using Apache FOP.

---

## Why This Design

This design keeps responsibilities clearly separated:

- XML focuses only on data
- XSLT and XSL-FO control layout and formatting
- Java code coordinates the transformation flow
- Apache FOP handles rendering

Because of this separation, layout changes can be made without modifying Java code, making the solution easier to extend and maintain.

---

## Notes

This project is intended for learning and demonstration purposes.  
The generated PDF file is created at runtime and is not intended to be committed to version control.

---

## License

MIT
