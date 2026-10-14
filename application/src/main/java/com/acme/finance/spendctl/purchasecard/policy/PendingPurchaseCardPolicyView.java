package com.acme.finance.spendctl.purchasecard.policy;

/** How screens and exports show a pending purchase card policy. */
public record PendingPurchaseCardPolicyView(
        String codeText,
        String label,
        String costCenter,
        String externalRefText,
        String createdAt,
        String durationMinutes,
        String statusLabel) {}
