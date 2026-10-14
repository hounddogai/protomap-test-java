package com.acme.finance.credit.collateral.collateralcycle;

/** How screens and exports show a collateral reservation. */
public record CollateralReservationView(
        String code,
        String name,
        String maximum,
        String description,
        String externalRef,
        String label,
        String statusLabel) {}
