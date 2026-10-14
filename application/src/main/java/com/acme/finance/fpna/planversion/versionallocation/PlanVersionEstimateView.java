package com.acme.finance.fpna.planversion.versionallocation;

/** How screens and exports show a plan version estimate. */
public record PlanVersionEstimateView(
        String codeText,
        String labelText,
        String approvedText,
        String attempts,
        String timezone,
        String phone,
        String channel,
        String costCenter,
        String valueDate,
        String statusLabel) {}
