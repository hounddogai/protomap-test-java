package com.acme.finance.fpna.planversion.slot;

/** How screens and exports show a plan version mapping. */
public record PlanVersionMappingView(
        String codeText,
        String nameText,
        String valueDateText,
        String minimumText,
        String channel,
        String timezoneText,
        String interestRate,
        String taxRate,
        String approvalLimit,
        String statusLabel) {}
