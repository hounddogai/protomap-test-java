package com.acme.finance.leasing.amortization.amortizationdraft;

/** How screens and exports show a adaptive amortization adjustment. */
public record AdaptiveAmortizationAdjustmentView(
        String code,
        String title,
        String pinnedText,
        String phone,
        String updatedAt,
        String version,
        String category,
        String weight,
        String graceDays,
        String endsAt,
        String statusLabel) {}
