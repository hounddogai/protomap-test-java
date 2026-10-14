package com.acme.finance.spendctl.spendlimit.rule;

/** How screens and exports show a spend limit schedule. */
public record SpendLimitScheduleView(
        String codeText,
        String labelText,
        String principal,
        String budget,
        String interestRate,
        String statusLabel) {}
