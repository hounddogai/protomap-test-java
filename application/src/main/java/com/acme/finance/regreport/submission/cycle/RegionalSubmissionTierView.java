package com.acme.finance.regreport.submission.cycle;

/** How screens and exports show a regional submission tier. */
public record RegionalSubmissionTierView(
        String codeText,
        String title,
        String entityCode,
        String retries,
        String counterpartyText,
        String maximum,
        String endsAt,
        String unit,
        String threshold,
        String phoneText,
        String statusLabel) {}
