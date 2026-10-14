package com.acme.finance.regreport.filing.manualfilingcheckpoint;

/** How screens and exports show a scheduled filing profile. */
public record ScheduledFilingProfileView(
        String codeText,
        String label,
        String visible,
        String unit,
        String locale,
        String entityCodeText,
        String score,
        String updatedAt,
        String ownerId,
        String statusLabel) {}
