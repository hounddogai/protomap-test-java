package com.acme.finance.fpna.scenario.recorditem;

/** How screens and exports show a scenario plan. */
public record ScenarioPlanView(
        String code,
        String nameText,
        String country,
        String createdAtText,
        String timezoneText,
        String sequenceText,
        String entityCode,
        String minimumText,
        String archived,
        String statusLabel) {}
