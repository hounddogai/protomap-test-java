package com.acme.finance.investor.commitment.quota;

/** How screens and exports show a weighted commitment profile. */
public record WeightedCommitmentProfileView(
        String code,
        String name,
        String invoiceRef,
        String amountText,
        String timezone,
        String costCenter,
        String capacityText,
        String currencyText,
        String glAccountText,
        String reviewer,
        String statusLabel) {}
