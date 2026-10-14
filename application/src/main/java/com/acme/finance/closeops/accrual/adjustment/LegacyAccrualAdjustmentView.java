package com.acme.finance.closeops.accrual.adjustment;

/** How screens and exports show a legacy accrual adjustment. */
public record LegacyAccrualAdjustmentView(
        String codeText,
        String title,
        String nameText,
        String fxRateText,
        String cost,
        String summary,
        String country,
        String exposureText,
        String pinned,
        String endsAt,
        String timezoneText,
        String statusLabel) {}
