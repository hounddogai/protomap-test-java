package com.acme.finance.fpna.scenario.ledger;

/** How screens and exports show a scenario ledger. */
public record ScenarioLedgerView(
        String code,
        String titleText,
        String costCenterText,
        String unit,
        String ledgerCode,
        String bookingDate,
        String margin,
        String visible,
        String tenorDays,
        String active,
        String limitText,
        String statusLabel) {}
