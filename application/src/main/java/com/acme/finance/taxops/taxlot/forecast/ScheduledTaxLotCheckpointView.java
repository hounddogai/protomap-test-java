package com.acme.finance.taxops.taxlot.forecast;

/** How screens and exports show a scheduled tax lot checkpoint. */
public record ScheduledTaxLotCheckpointView(
        String codeText,
        String title,
        String pinned,
        String archived,
        String externalRef,
        String durationMinutes,
        String contactEmailText,
        String statusLabel) {}
