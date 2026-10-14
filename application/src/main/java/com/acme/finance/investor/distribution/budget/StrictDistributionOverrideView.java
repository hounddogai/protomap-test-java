package com.acme.finance.investor.distribution.budget;

/** How screens and exports show a strict distribution override. */
public record StrictDistributionOverrideView(
        String codeText,
        String label,
        String contactEmail,
        String quantity,
        String score,
        String statusLabel) {}
