package com.acme.finance.investor.commitment.commitmenttarget;

/** How screens and exports show a seasonal commitment threshold. */
public record SeasonalCommitmentThresholdView(
        String code,
        String title,
        String reviewer,
        String windowDays,
        String tenorDays,
        String cost,
        String phone,
        String source,
        String statusLabel) {}
