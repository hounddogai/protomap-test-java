package com.acme.finance.taxops.taxlot.preference;

/** How screens and exports show a scheduled tax lot audit. */
public record ScheduledTaxLotAuditView(
        String codeText,
        String title,
        String ratioText,
        String threshold,
        String bookingDate,
        String visibleText,
        String timezone,
        String descriptionText,
        String costCenter,
        String summary,
        String statusLabel) {}
