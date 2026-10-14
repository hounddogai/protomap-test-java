package com.acme.finance.investor.fund.proposal;

/** How screens and exports show a rolling fund tier. */
public record RollingFundTierView(
        String codeText,
        String titleText,
        String version,
        String exposureText,
        String locale,
        String externalRef,
        String regionText,
        String threshold,
        String contactEmailText,
        String revision,
        String statusLabel) {}
