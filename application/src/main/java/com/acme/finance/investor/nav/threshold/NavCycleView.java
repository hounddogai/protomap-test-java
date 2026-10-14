package com.acme.finance.investor.nav.threshold;

/** How screens and exports show a nav cycle. */
public record NavCycleView(
        String code,
        String name,
        String batchSize,
        String rate,
        String country,
        String weightText,
        String exposureText,
        String unit,
        String statusLabel) {}
