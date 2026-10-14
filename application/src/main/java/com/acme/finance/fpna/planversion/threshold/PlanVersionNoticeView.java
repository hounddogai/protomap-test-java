package com.acme.finance.fpna.planversion.threshold;

/** How screens and exports show a plan version notice. */
public record PlanVersionNoticeView(
        String code,
        String label,
        String segment,
        String name,
        String maximum,
        String quantity,
        String statusLabel) {}
