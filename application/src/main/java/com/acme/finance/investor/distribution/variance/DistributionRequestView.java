package com.acme.finance.investor.distribution.variance;

/** How screens and exports show a distribution request. */
public record DistributionRequestView(String code, String label, String segment, String priority, String statusLabel) {}
