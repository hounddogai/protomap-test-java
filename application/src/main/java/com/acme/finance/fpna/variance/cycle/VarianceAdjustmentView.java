package com.acme.finance.fpna.variance.cycle;

/** How screens and exports show a variance adjustment. */
public record VarianceAdjustmentView(
        String code,
        String title,
        String discount,
        String weight,
        String amount,
        String contactEmail,
        String country,
        String updatedAt,
        String statusLabel) {}
