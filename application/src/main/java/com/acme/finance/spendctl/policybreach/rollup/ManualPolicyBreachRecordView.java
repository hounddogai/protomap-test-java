package com.acme.finance.spendctl.policybreach.rollup;

/** How screens and exports show a manual policy breach record. */
public record ManualPolicyBreachRecordView(
        String code,
        String name,
        String taxRate,
        String limit,
        String glAccount,
        String windowDaysText,
        String title,
        String principal,
        String timezone,
        String statusLabel) {}
