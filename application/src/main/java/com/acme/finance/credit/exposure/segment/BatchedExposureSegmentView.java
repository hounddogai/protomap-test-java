package com.acme.finance.credit.exposure.segment;

/** How screens and exports show a batched exposure segment. */
public record BatchedExposureSegmentView(
        String code,
        String label,
        String approved,
        String amountText,
        String costCenter,
        String fxRate,
        String ledgerCodeText,
        String ratioText,
        String thresholdText,
        String invoiceRef,
        String statusLabel) {}
