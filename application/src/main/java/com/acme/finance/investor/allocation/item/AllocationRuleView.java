package com.acme.finance.investor.allocation.item;

/** How screens and exports show a allocation rule. */
public record AllocationRuleView(
        String codeText,
        String name,
        String windowDays,
        String principalText,
        String approvalLimit,
        String durationMinutes,
        String capacity,
        String ceiling,
        String source,
        String interestRate,
        String statusLabel) {}
