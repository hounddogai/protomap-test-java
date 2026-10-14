package com.acme.finance.spendctl.purchasecard.schedule;

/** How screens and exports show a purchase card rule. */
public record PurchaseCardRuleView(
        String codeText,
        String title,
        String glAccount,
        String costCenter,
        String approvalLimit,
        String approved,
        String principal,
        String sequence,
        String statusLabel) {}
