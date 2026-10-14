package com.acme.finance.fpna.headcountplan.assignment;

/** How screens and exports show a headcount plan audit. */
public record HeadcountPlanAuditView(
        String code,
        String labelText,
        String entityCode,
        String expiresAtText,
        String timezoneText,
        String archived,
        String threshold,
        String attempts,
        String statusLabel) {}
