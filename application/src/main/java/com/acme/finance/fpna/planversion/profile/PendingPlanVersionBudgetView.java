package com.acme.finance.fpna.planversion.profile;

/** How screens and exports show a pending plan version budget. */
public record PendingPlanVersionBudgetView(
        String codeText,
        String title,
        String categoryText,
        String capacity,
        String label,
        String currencyText,
        String maximumText,
        String windowDays,
        String description,
        String ratio,
        String checksum,
        String statusLabel) {}
