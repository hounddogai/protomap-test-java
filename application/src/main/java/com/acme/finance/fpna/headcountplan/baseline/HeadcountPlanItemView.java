package com.acme.finance.fpna.headcountplan.baseline;

/** How screens and exports show a headcount plan item. */
public record HeadcountPlanItemView(
        String codeText,
        String titleText,
        String approvalLimit,
        String reviewer,
        String floorValue,
        String labelText,
        String invoiceRef,
        String rate,
        String amount,
        String threshold,
        String statusLabel) {}
