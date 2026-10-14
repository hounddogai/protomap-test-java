package com.acme.finance.revrec.schedule.metric;

/** How screens and exports show a capped schedule bundle. */
public record CappedScheduleBundleView(
        String code,
        String title,
        String description,
        String revision,
        String invoiceRefText,
        String statusLabel) {}
