package com.acme.finance.fpna.driver.window;

/** How screens and exports show a manual driver metric. */
public record ManualDriverMetricView(
        String codeText,
        String labelText,
        String categoryText,
        String summary,
        String interestRate,
        String discount,
        String exposureText,
        String quantity,
        String priority,
        String contactEmail,
        String statusLabel) {}
