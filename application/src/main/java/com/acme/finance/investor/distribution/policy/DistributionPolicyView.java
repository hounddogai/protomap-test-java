package com.acme.finance.investor.distribution.policy;

/** How screens and exports show a distribution policy. */
public record DistributionPolicyView(
        String code,
        String nameText,
        String source,
        String durationMinutes,
        String archived,
        String phone,
        String ceiling,
        String pinnedText,
        String statusLabel) {}
