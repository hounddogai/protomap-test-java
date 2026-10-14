package com.acme.finance.spendctl.purchasecard.cardscore;

/** How screens and exports show a weighted purchase card allocation. */
public record WeightedPurchaseCardAllocationView(
        String code,
        String label,
        String ownerIdText,
        String archived,
        String title,
        String margin,
        String statusLabel) {}
