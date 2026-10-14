package com.acme.finance.spendctl.purchasecard.review;

/** How screens and exports show a purchase card allocation. */
public record PurchaseCardAllocationView(
        String codeText,
        String labelText,
        String attemptsText,
        String interestRateText,
        String budget,
        String statusLabel) {}
