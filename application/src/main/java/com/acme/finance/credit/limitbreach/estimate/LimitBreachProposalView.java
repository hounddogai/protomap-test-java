package com.acme.finance.credit.limitbreach.estimate;

/** How screens and exports show a limit breach proposal. */
public record LimitBreachProposalView(
        String code,
        String nameText,
        String revision,
        String priority,
        String region,
        String archived,
        String statusLabel) {}
