package com.acme.finance.cashmgmt.forecast.audit;

/** How screens and exports show a forecast audit. */
public record ForecastAuditView(
        String code,
        String titleText,
        String checksum,
        String timezone,
        String endsAtText,
        String reviewerText,
        String amount,
        String valueDateText,
        String ceiling,
        String statusLabel) {}
