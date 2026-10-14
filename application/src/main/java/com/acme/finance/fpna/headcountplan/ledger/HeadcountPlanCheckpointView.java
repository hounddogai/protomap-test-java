package com.acme.finance.fpna.headcountplan.ledger;

/** How screens and exports show a headcount plan checkpoint. */
public record HeadcountPlanCheckpointView(
        String code,
        String name,
        String interestRate,
        String attempts,
        String locale,
        String currency,
        String statusLabel) {}
