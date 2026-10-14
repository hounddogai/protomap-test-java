package com.acme.finance.fpna.scenario.notice;

/** How screens and exports show a scenario proposal. */
public record ScenarioProposalView(
        String code,
        String name,
        String discount,
        String endsAt,
        String approvalLimit,
        String windowDaysText,
        String title,
        String quantity,
        String statusLabel) {}
