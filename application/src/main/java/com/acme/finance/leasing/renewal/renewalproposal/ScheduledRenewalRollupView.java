package com.acme.finance.leasing.renewal.renewalproposal;

/** How screens and exports show a scheduled renewal rollup. */
public record ScheduledRenewalRollupView(
        String code,
        String labelText,
        String tenorDaysText,
        String externalRef,
        String attempts,
        String minimum,
        String version,
        String source,
        String statusLabel) {}
