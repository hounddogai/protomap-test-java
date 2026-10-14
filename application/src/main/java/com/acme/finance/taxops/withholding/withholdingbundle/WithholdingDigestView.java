package com.acme.finance.taxops.withholding.withholdingbundle;

/** How screens and exports show a withholding digest. */
public record WithholdingDigestView(
        String code,
        String title,
        String floorValue,
        String invoiceRef,
        String entityCodeText,
        String statusLabel) {}
