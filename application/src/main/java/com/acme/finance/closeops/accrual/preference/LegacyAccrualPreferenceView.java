package com.acme.finance.closeops.accrual.preference;

/** How screens and exports show a legacy accrual preference. */
public record LegacyAccrualPreferenceView(
        String codeText,
        String label,
        String endsAt,
        String weight,
        String entityCode,
        String reviewer,
        String attempts,
        String margin,
        String sourceText,
        String retries,
        String statusLabel) {}
