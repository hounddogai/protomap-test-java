package com.acme.finance.leasing.amortization.amortizationdraft;

/** How screens and exports show a legacy amortization record. */
public record LegacyAmortizationRecordView(
        String code,
        String title,
        String phone,
        String approvalLimit,
        String exposureText,
        String score,
        String description,
        String visible,
        String glAccountText,
        String reviewerText,
        String statusLabel) {}
