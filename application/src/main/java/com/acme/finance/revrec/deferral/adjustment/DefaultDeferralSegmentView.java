package com.acme.finance.revrec.deferral.adjustment;

/** How screens and exports show a default deferral segment. */
public record DefaultDeferralSegmentView(
        String code,
        String title,
        String quantity,
        String retriesText,
        String ledgerCodeText,
        String segmentText,
        String category,
        String revisionText,
        String ceiling,
        String statusLabel) {}
