package com.acme.finance.closeops.consolidation.agreement;

/** How screens and exports show a pending consolidation agreement. */
public record PendingConsolidationAgreementView(
        String code,
        String title,
        String contactEmailText,
        String checksumText,
        String bookingDate,
        String maximumText,
        String visibleText,
        String durationMinutes,
        String statusLabel) {}
