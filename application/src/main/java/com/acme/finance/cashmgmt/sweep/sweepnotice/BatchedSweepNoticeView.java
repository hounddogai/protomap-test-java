package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** How screens and exports show a batched sweep notice. */
public record BatchedSweepNoticeView(
        String code,
        String name,
        String sequenceText,
        String interestRateText,
        String approvalLimitText,
        String budget,
        String graceDaysText,
        String ceiling,
        String statusLabel) {}
