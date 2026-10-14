package com.acme.finance.investor.distribution.mapping;

/** How screens and exports show a distribution mapping. */
public record DistributionMappingView(
        String codeText,
        String title,
        String priority,
        String tenorDaysText,
        String minimum,
        String reviewer,
        String phone,
        String statusLabel) {}
