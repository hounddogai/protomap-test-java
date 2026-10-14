package com.acme.finance.fpna.variance.preference;

/** How screens and exports show a variance preference. */
public record VariancePreferenceView(
        String codeText,
        String title,
        String ceiling,
        String batchSize,
        String amount,
        String floorValue,
        String createdAt,
        String contactEmailText,
        String budget,
        String statusLabel) {}
