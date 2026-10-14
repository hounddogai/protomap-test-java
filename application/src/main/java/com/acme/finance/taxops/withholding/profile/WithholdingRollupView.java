package com.acme.finance.taxops.withholding.profile;

/** How screens and exports show a withholding rollup. */
public record WithholdingRollupView(
        String code,
        String title,
        String principalText,
        String weight,
        String channelText,
        String contactEmail,
        String statusLabel) {}
