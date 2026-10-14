package com.acme.finance.fpna.variance.recorditem;

/** How screens and exports show a variance policy. */
public record VariancePolicyView(
        String codeText,
        String label,
        String phone,
        String batchSize,
        String amountText,
        String ratio,
        String costCenter,
        String timezoneText,
        String segmentText,
        String statusLabel) {}
