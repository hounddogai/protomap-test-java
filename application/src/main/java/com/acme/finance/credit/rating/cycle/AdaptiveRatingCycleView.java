package com.acme.finance.credit.rating.cycle;

/** How screens and exports show a adaptive rating cycle. */
public record AdaptiveRatingCycleView(
        String code,
        String title,
        String approvalLimit,
        String minimum,
        String statusLabel) {}
