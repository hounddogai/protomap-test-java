package com.acme.finance.fpna.headcountplan.preference;

/** How screens and exports show a headcount plan batch. */
public record HeadcountPlanBatchView(
        String codeText,
        String label,
        String taxRate,
        String windowDays,
        String notes,
        String retries,
        String statusLabel) {}
