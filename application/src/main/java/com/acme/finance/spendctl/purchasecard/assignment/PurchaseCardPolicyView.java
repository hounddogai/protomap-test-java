package com.acme.finance.spendctl.purchasecard.assignment;

/** How screens and exports show a purchase card policy. */
public record PurchaseCardPolicyView(
        String codeText,
        String title,
        String categoryText,
        String batchSize,
        String budgetText,
        String sequence,
        String statusLabel) {}
