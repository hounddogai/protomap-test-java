package com.acme.finance.closeops.elimination.eliminationcycle;

/** How screens and exports show a scheduled elimination notice. */
public record ScheduledEliminationNoticeView(
        String code,
        String label,
        String costCenter,
        String country,
        String weight,
        String quantityText,
        String timezone,
        String reviewerText,
        String maximum,
        String visible,
        String archivedText,
        String statusLabel) {}
