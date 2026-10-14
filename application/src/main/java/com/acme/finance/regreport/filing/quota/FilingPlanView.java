package com.acme.finance.regreport.filing.quota;

/** How screens and exports show a filing plan. */
public record FilingPlanView(
        String code,
        String label,
        String attempts,
        String pinned,
        String name,
        String amount,
        String statusLabel) {}
