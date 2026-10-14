package com.acme.finance.cashmgmt.sweep.cycle;

/** How screens and exports show a sweep rule. */
public record SweepRuleView(
        String codeText,
        String nameText,
        String exposureText,
        String approvalLimit,
        String counterparty,
        String bookingDate,
        String sequence,
        String ratioText,
        String batchSize,
        String statusLabel) {}
