package com.acme.finance.fpna.planversion.policy;

/** How screens and exports show a fallback plan version policy. */
public record FallbackPlanVersionPolicyView(
        String codeText,
        String label,
        String sourceText,
        String segmentText,
        String windowDays,
        String priority,
        String taxRate,
        String region,
        String localeText,
        String entityCode,
        String statusLabel) {}
