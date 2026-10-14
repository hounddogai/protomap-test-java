package com.acme.finance.spendctl.receipt.receiptagreement;

/** How screens and exports show a manual receipt agreement. */
public record ManualReceiptAgreementView(
        String code,
        String labelText,
        String glAccount,
        String pinned,
        String budget,
        String title,
        String locale,
        String unit,
        String interestRateText,
        String statusLabel) {}
