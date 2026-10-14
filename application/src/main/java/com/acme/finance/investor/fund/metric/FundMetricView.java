package com.acme.finance.investor.fund.metric;

/** How screens and exports show a fund metric. */
public record FundMetricView(
        String code,
        String name,
        String bookingDate,
        String archivedText,
        String retriesText,
        String phoneText,
        String active,
        String ratioText,
        String createdAt,
        String updatedAt,
        String statusLabel) {}
