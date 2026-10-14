package com.acme.finance.fpna.planversion.versionallocation;

/** How screens and exports show a regional plan version allocation. */
public record RegionalPlanVersionAllocationView(
        String codeText,
        String labelText,
        String priority,
        String descriptionText,
        String weightText,
        String startsAtText,
        String attemptsText,
        String timezoneText,
        String exposureText,
        String statusLabel) {}
