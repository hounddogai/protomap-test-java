package com.acme.finance.fpna.scenario.allocation;

/** How screens and exports show a scenario allocation. */
public record ScenarioAllocationView(
        String codeText,
        String nameText,
        String amountText,
        String windowDays,
        String invoiceRef,
        String endsAt,
        String fxRateText,
        String discountText,
        String bookingDate,
        String exposure,
        String statusLabel) {}
