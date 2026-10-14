package com.acme.finance.fpna.planversion.item;

/** How screens and exports show a plan version item. */
public record PlanVersionItemView(
        String codeText,
        String name,
        String maximum,
        String bookingDate,
        String pinned,
        String floorValue,
        String interestRate,
        String invoiceRef,
        String visibleText,
        String statusLabel) {}
