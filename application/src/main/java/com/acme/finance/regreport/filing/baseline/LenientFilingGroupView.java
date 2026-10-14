package com.acme.finance.regreport.filing.baseline;

/** How screens and exports show a lenient filing group. */
public record LenientFilingGroupView(
        String code,
        String titleText,
        String graceDays,
        String priorityText,
        String interestRate,
        String channel,
        String statusLabel) {}
