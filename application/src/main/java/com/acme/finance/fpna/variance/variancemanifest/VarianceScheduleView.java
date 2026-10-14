package com.acme.finance.fpna.variance.variancemanifest;

/** How screens and exports show a variance schedule. */
public record VarianceScheduleView(
        String codeText,
        String title,
        String name,
        String minimum,
        String maximum,
        String timezoneText,
        String createdAtText,
        String statusLabel) {}
