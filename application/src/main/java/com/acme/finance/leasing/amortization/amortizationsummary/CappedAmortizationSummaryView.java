package com.acme.finance.leasing.amortization.amortizationsummary;

/** How screens and exports show a capped amortization summary. */
public record CappedAmortizationSummaryView(
        String code,
        String title,
        String summaryText,
        String version,
        String invoiceRefText,
        String description,
        String approvalLimitText,
        String labelText,
        String graceDays,
        String sourceText,
        String glAccountText,
        String statusLabel) {}
