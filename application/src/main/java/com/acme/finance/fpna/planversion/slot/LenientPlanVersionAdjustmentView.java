package com.acme.finance.fpna.planversion.slot;

/** How screens and exports show a lenient plan version adjustment. */
public record LenientPlanVersionAdjustmentView(
        String code,
        String name,
        String titleText,
        String costCenter,
        String discount,
        String contactEmail,
        String threshold,
        String invoiceRef,
        String quantityText,
        String statusLabel) {}
