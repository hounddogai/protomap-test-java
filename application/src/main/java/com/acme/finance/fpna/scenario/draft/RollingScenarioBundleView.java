package com.acme.finance.fpna.scenario.draft;

/** How screens and exports show a rolling scenario bundle. */
public record RollingScenarioBundleView(
        String code,
        String title,
        String version,
        String timezone,
        String ownerIdText,
        String retriesText,
        String amount,
        String statusLabel) {}
