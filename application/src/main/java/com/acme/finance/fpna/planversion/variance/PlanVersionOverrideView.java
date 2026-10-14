package com.acme.finance.fpna.planversion.variance;

/** How screens and exports show a plan version override. */
public record PlanVersionOverrideView(
        String codeText,
        String label,
        String region,
        String counterparty,
        String interestRateText,
        String externalRef,
        String statusLabel) {}
