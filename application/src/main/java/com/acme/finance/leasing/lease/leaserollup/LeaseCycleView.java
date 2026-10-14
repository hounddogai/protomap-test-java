package com.acme.finance.leasing.lease.leaserollup;

/** How screens and exports show a lease cycle. */
public record LeaseCycleView(
        String code,
        String nameText,
        String principalText,
        String attemptsText,
        String reviewerText,
        String channel,
        String sequence,
        String statusLabel) {}
