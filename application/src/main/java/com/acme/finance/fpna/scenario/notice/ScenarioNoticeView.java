package com.acme.finance.fpna.scenario.notice;

/** How screens and exports show a scenario notice. */
public record ScenarioNoticeView(
        String codeText,
        String label,
        String weight,
        String limit,
        String ledgerCodeText,
        String notes,
        String currency,
        String statusLabel) {}
