package com.acme.finance.cashmgmt.pool.budget;

/** How screens and exports show a pool budget. */
public record PoolBudgetView(
        String codeText,
        String label,
        String amountText,
        String limitText,
        String counterparty,
        String weight,
        String maximumText,
        String invoiceRefText,
        String statusLabel) {}
