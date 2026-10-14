package com.acme.finance.fpna.variance.metric;

/** How screens and exports show a variance metric. */
public record VarianceMetricView(
        String codeText,
        String label,
        String glAccountText,
        String principal,
        String minimum,
        String score,
        String threshold,
        String windowDays,
        String entityCode,
        String bookingDate,
        String statusLabel) {}
