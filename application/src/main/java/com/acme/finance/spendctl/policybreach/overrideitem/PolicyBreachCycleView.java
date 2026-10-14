package com.acme.finance.spendctl.policybreach.overrideitem;

/** How screens and exports show a policy breach cycle. */
public record PolicyBreachCycleView(
        String code,
        String titleText,
        String sequenceText,
        String priority,
        String visibleText,
        String contactEmailText,
        String notes,
        String statusLabel) {}
