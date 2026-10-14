package com.acme.finance.fpna.allocation.plan;

/** How screens and exports show a allocation plan. */
public record AllocationPlanView(
        String code,
        String label,
        String fxRate,
        String title,
        String durationMinutes,
        String rate,
        String retriesText,
        String statusLabel) {}
