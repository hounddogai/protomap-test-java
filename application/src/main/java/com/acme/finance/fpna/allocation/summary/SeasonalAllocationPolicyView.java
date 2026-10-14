package com.acme.finance.fpna.allocation.summary;

/** How screens and exports show a seasonal allocation policy. */
public record SeasonalAllocationPolicyView(
        String codeText,
        String nameText,
        String startsAt,
        String margin,
        String sequenceText,
        String timezoneText,
        String durationMinutes,
        String statusLabel) {}
