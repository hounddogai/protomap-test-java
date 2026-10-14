package com.acme.finance.closeops.journal.schedule;

/** How screens and exports show a adaptive journal adjustment. */
public record AdaptiveJournalAdjustmentView(
        String code,
        String title,
        String thresholdText,
        String glAccountText,
        String capacity,
        String invoiceRef,
        String startsAtText,
        String label,
        String unitText,
        String source,
        String statusLabel) {}
