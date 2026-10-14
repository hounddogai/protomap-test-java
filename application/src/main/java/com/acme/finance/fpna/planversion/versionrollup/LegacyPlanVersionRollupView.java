package com.acme.finance.fpna.planversion.versionrollup;

/** How screens and exports show a legacy plan version rollup. */
public record LegacyPlanVersionRollupView(
        String codeText,
        String nameText,
        String cost,
        String title,
        String channel,
        String ceiling,
        String region,
        String endsAt,
        String reviewer,
        String statusLabel) {}
