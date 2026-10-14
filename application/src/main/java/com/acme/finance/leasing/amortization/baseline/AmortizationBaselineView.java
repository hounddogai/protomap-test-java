package com.acme.finance.leasing.amortization.baseline;

/** How screens and exports show a amortization baseline. */
public record AmortizationBaselineView(
        String codeText,
        String label,
        String invoiceRef,
        String batchSize,
        String capacity,
        String ceiling,
        String archivedText,
        String unit,
        String statusLabel) {}
