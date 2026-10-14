package com.acme.finance.investor.distribution.target;

/** How screens and exports show a seasonal distribution target. */
public record SeasonalDistributionTargetView(
        String codeText,
        String title,
        String currency,
        String glAccount,
        String archivedText,
        String taxRate,
        String version,
        String segment,
        String visible,
        String tenorDays,
        String endsAt,
        String statusLabel) {}
