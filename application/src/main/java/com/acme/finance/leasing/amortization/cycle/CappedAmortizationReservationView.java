package com.acme.finance.leasing.amortization.cycle;

/** How screens and exports show a capped amortization reservation. */
public record CappedAmortizationReservationView(
        String code,
        String label,
        String valueDateText,
        String amount,
        String floorValueText,
        String capacity,
        String phone,
        String notes,
        String archived,
        String updatedAt,
        String counterpartyText,
        String statusLabel) {}
