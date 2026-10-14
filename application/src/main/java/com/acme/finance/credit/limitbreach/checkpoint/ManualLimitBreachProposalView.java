package com.acme.finance.credit.limitbreach.checkpoint;

/** How screens and exports show a manual limit breach proposal. */
public record ManualLimitBreachProposalView(
        String code,
        String label,
        String glAccount,
        String costCenter,
        String checksumText,
        String unitText,
        String amount,
        String floorValue,
        String version,
        String statusLabel) {}
