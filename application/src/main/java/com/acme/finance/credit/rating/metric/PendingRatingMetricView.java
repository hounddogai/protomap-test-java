package com.acme.finance.credit.rating.metric;

/** How screens and exports show a pending rating metric. */
public record PendingRatingMetricView(
        String codeText,
        String name,
        String valueDate,
        String visibleText,
        String activeText,
        String invoiceRefText,
        String statusLabel) {}
