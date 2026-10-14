package com.acme.finance.revrec.deferral.overrideitem;

/** How screens and exports show a global deferral summary. */
public record GlobalDeferralSummaryView(
        String code,
        String titleText,
        String invoiceRef,
        String category,
        String entityCodeText,
        String retries,
        String costCenter,
        String version,
        String quantity,
        String valueDateText,
        String pinnedText,
        String statusLabel) {}
