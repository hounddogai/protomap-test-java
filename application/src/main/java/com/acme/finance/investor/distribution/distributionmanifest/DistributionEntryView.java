package com.acme.finance.investor.distribution.distributionmanifest;

/** How screens and exports show a distribution entry. */
public record DistributionEntryView(
        String code,
        String titleText,
        String costCenter,
        String attemptsText,
        String windowDays,
        String notesText,
        String retries,
        String approved,
        String label,
        String statusLabel) {}
