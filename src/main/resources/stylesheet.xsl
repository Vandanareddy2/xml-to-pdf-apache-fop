<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet
        version="1.0"
        xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
        xmlns:fo="http://www.w3.org/1999/XSL/Format">

    <!-- Entry point for the transformation -->
    <xsl:template match="/">

        <fo:root>

            <!-- Define page layout -->
            <fo:layout-master-set>
                <fo:simple-page-master
                        master-name="A4"
                        page-width="21cm"
                        page-height="29.7cm"
                        margin="2cm">
                    <fo:region-body/>
                </fo:simple-page-master>
            </fo:layout-master-set>

            <!-- Start page content -->
            <fo:page-sequence master-reference="A4">
                <fo:flow flow-name="xsl-region-body">

                    <!-- Loop through each invoice -->
                    <xsl:for-each select="invoices/invoice">

                        <fo:block font-size="18pt"
                                  font-weight="bold"
                                  space-after="10pt">
                            Invoice
                        </fo:block>

                        <fo:block>
                            Invoice Number:
                            <xsl:value-of select="invoiceNumber"/>
                        </fo:block>

                        <fo:block>
                            Invoice Date:
                            <xsl:value-of select="invoiceDate"/>
                        </fo:block>

                        <fo:block>
                            Customer Name:
                            <xsl:value-of select="customerName"/>
                        </fo:block>

                        <fo:block space-after="15pt">
                            Amount:
                            <xsl:value-of select="amount"/>
                        </fo:block>

                        <!-- Space between invoices -->
                        <fo:block space-after="20pt"/>

                    </xsl:for-each>

                </fo:flow>
            </fo:page-sequence>

        </fo:root>

    </xsl:template>

</xsl:stylesheet>
