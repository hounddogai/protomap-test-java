package com.acme.finance.cashmgmt.pool.budget;

/** How screens and exports show a tiered pool agreement. */
public record TieredPoolAgreementView(
        String codeText,
        String name,
        String externalRef,
        String threshold,
        String descriptionText,
        String amountText,
        String counterparty,
        String floorValue,
        String ratio,
        String statusLabel) {}
