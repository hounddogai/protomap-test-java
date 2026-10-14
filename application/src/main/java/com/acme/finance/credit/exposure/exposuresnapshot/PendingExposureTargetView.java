package com.acme.finance.credit.exposure.exposuresnapshot;

/** How screens and exports show a pending exposure target. */
public record PendingExposureTargetView(
        String codeText,
        String titleText,
        String createdAt,
        String glAccount,
        String statusLabel) {}
