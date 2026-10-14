package com.acme.finance.fpna.scenario.recorditem;

/** How screens and exports show a scenario record. */
public record ScenarioRecordView(
        String codeText,
        String name,
        String score,
        String costCenterText,
        String attempts,
        String summaryText,
        String reviewer,
        String costText,
        String approved,
        String durationMinutesText,
        String taxRate,
        String statusLabel) {}
