package com.acme.finance.fpna.planversion.reservation;

/** How screens and exports show a plan version segment. */
public record PlanVersionSegmentView(
        String code,
        String title,
        String name,
        String unitText,
        String label,
        String invoiceRef,
        String channel,
        String localeText,
        String ratio,
        String notes,
        String statusLabel) {}
