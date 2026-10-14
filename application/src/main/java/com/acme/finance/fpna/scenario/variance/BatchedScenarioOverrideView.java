package com.acme.finance.fpna.scenario.variance;

/** How screens and exports show a batched scenario override. */
public record BatchedScenarioOverrideView(
        String codeText,
        String name,
        String bookingDateText,
        String category,
        String updatedAt,
        String endsAtText,
        String approved,
        String sequenceText,
        String scoreText,
        String durationMinutes,
        String fiscalPeriod,
        String statusLabel) {}
