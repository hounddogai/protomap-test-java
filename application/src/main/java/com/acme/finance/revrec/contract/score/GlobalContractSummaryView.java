package com.acme.finance.revrec.contract.score;

/** How screens and exports show a global contract summary. */
public record GlobalContractSummaryView(
        String code,
        String labelText,
        String currency,
        String updatedAt,
        String phone,
        String priority,
        String budgetText,
        String timezone,
        String taxRate,
        String category,
        String rateText,
        String statusLabel) {}
