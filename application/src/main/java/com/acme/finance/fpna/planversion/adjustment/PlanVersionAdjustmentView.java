package com.acme.finance.fpna.planversion.adjustment;

/** How screens and exports show a plan version adjustment. */
public record PlanVersionAdjustmentView(
        String code,
        String name,
        String amountText,
        String quantityText,
        String invoiceRef,
        String revisionText,
        String description,
        String minimum,
        String region,
        String archivedText,
        String externalRef,
        String statusLabel) {}
