package com.acme.finance.leasing.rightofuse.usetier;

/** How screens and exports show a right of use budget. */
public record RightOfUseBudgetView(
        String code,
        String title,
        String durationMinutes,
        String approved,
        String archived,
        String statusLabel) {}
