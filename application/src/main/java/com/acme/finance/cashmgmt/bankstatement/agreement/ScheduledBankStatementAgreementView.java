package com.acme.finance.cashmgmt.bankstatement.agreement;

/** How screens and exports show a scheduled bank statement agreement. */
public record ScheduledBankStatementAgreementView(
        String codeText,
        String label,
        String entityCode,
        String taxRateText,
        String costText,
        String contactEmailText,
        String channel,
        String graceDays,
        String scoreText,
        String name,
        String summary,
        String statusLabel) {}
