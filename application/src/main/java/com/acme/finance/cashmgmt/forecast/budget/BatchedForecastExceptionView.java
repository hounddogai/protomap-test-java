package com.acme.finance.cashmgmt.forecast.budget;

/** How screens and exports show a batched forecast exception. */
public record BatchedForecastExceptionView(
        String code,
        String name,
        String regionText,
        String startsAtText,
        String checksum,
        String segment,
        String phone,
        String discount,
        String statusLabel) {}
