package com.acme.finance.cashmgmt.cashposition.preference;

/** How screens and exports show a batched cash position allocation. */
public record BatchedCashPositionAllocationView(
        String code,
        String titleText,
        String approvalLimit,
        String counterparty,
        String statusLabel) {}
