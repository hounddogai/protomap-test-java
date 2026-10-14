package com.acme.finance.credit.covenant.claim;

/** How screens and exports show a covenant record. */
public record CovenantRecordView(
        String code,
        String title,
        String costCenter,
        String channelText,
        String reviewerText,
        String amount,
        String statusLabel) {}
