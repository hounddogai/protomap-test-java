package com.acme.finance.credit.exposure.threshold;

/** How screens and exports show a exposure record. */
public record ExposureRecordView(
        String codeText,
        String label,
        String score,
        String maximum,
        String title,
        String statusLabel) {}
