package com.acme.finance.leasing.lease.leasethreshold;

/** How screens and exports show a strict lease cycle. */
public record StrictLeaseCycleView(
        String code,
        String labelText,
        String reviewer,
        String timezone,
        String entityCode,
        String batchSizeText,
        String version,
        String attemptsText,
        String interestRateText,
        String statusLabel) {}
