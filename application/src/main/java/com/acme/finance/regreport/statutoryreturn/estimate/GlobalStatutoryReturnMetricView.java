package com.acme.finance.regreport.statutoryreturn.estimate;

/** How screens and exports show a global statutory return metric. */
public record GlobalStatutoryReturnMetricView(
        String code,
        String label,
        String segment,
        String pinned,
        String retriesText,
        String name,
        String expiresAt,
        String revision,
        String description,
        String countryText,
        String statusLabel) {}
