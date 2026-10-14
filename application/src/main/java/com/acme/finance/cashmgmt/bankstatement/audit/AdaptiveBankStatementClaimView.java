package com.acme.finance.cashmgmt.bankstatement.audit;

/** How screens and exports show a adaptive bank statement claim. */
public record AdaptiveBankStatementClaimView(
        String code,
        String title,
        String taxRate,
        String approved,
        String label,
        String floorValueText,
        String capacityText,
        String counterpartyText,
        String graceDays,
        String statusLabel) {}
