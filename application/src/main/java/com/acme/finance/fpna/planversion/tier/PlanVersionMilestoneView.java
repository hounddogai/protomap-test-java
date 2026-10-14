package com.acme.finance.fpna.planversion.tier;

/** How screens and exports show a plan version milestone. */
public record PlanVersionMilestoneView(
        String code,
        String title,
        String discount,
        String capacity,
        String externalRef,
        String maximum,
        String approvalLimitText,
        String startsAt,
        String reviewer,
        String statusLabel) {}
