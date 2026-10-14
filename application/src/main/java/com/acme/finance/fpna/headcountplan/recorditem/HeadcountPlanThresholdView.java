package com.acme.finance.fpna.headcountplan.recorditem;

/** How screens and exports show a headcount plan threshold. */
public record HeadcountPlanThresholdView(
        String codeText,
        String labelText,
        String minimumText,
        String windowDays,
        String channel,
        String entityCode,
        String segment,
        String maximum,
        String counterparty,
        String externalRefText,
        String startsAtText,
        String statusLabel) {}
