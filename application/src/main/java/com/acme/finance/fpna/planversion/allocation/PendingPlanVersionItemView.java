package com.acme.finance.fpna.planversion.allocation;

/** How screens and exports show a pending plan version item. */
public record PendingPlanVersionItemView(
        String code,
        String title,
        String createdAt,
        String priorityText,
        String updatedAtText,
        String archived,
        String ledgerCodeText,
        String visibleText,
        String valueDate,
        String statusLabel) {}
