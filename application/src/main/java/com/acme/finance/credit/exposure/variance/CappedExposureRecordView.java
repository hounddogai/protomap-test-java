package com.acme.finance.credit.exposure.variance;

/** How screens and exports show a capped exposure record. */
public record CappedExposureRecordView(
        String code,
        String nameText,
        String margin,
        String phone,
        String description,
        String taxRate,
        String invoiceRef,
        String statusLabel) {}
