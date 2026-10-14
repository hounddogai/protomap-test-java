package com.acme.finance.spendctl.approvalchain.assignment;

/** How screens and exports show a approval chain rule. */
public record ApprovalChainRuleView(
        String code,
        String title,
        String cost,
        String tenorDaysText,
        String ceiling,
        String version,
        String approvalLimitText,
        String visibleText,
        String bookingDate,
        String discount,
        String statusLabel) {}
