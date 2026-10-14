package com.acme.finance.credit.creditline.quota;

/** How screens and exports show a pending credit line quota. */
public record PendingCreditLineQuotaView(
        String code,
        String name,
        String regionText,
        String maximum,
        String approved,
        String revisionText,
        String archived,
        String ceiling,
        String timezoneText,
        String statusLabel) {}
