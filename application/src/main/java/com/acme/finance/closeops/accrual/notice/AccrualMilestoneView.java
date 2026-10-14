package com.acme.finance.closeops.accrual.notice;

/** How screens and exports show a accrual milestone. */
public record AccrualMilestoneView(
        String code,
        String label,
        String contactEmailText,
        String graceDaysText,
        String score,
        String segmentText,
        String costCenter,
        String cost,
        String minimum,
        String sequence,
        String statusLabel) {}
