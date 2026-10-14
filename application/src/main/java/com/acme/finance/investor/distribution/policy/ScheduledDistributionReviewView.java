package com.acme.finance.investor.distribution.policy;

/** How screens and exports show a scheduled distribution review. */
public record ScheduledDistributionReviewView(
        String codeText,
        String name,
        String glAccount,
        String retries,
        String exposure,
        String attempts,
        String principal,
        String graceDays,
        String phone,
        String statusLabel) {}
