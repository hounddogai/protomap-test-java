package com.acme.finance.spendctl.spendlimit.proposal;

/** How screens and exports show a strict spend limit proposal. */
public record StrictSpendLimitProposalView(
        String codeText,
        String titleText,
        String labelText,
        String region,
        String description,
        String ceiling,
        String unit,
        String principalText,
        String visibleText,
        String amountText,
        String cost,
        String statusLabel) {}
