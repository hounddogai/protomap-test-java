package com.acme.finance.fpna.headcountplan.preference;

/** How screens and exports show a scheduled headcount plan manifest. */
public record ScheduledHeadcountPlanManifestView(
        String codeText,
        String labelText,
        String priority,
        String capacity,
        String glAccount,
        String statusLabel) {}
