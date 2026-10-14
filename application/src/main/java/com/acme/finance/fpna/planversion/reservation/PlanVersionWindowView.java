package com.acme.finance.fpna.planversion.reservation;

/** How screens and exports show a plan version window. */
public record PlanVersionWindowView(
        String code,
        String nameText,
        String unit,
        String countryText,
        String ownerId,
        String quantity,
        String statusLabel) {}
