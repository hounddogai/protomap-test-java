package com.acme.finance.fpna.headcountplan.checkpoint;

/** How screens and exports show a headcount plan reservation. */
public record HeadcountPlanReservationView(
        String code,
        String label,
        String fiscalPeriod,
        String limitText,
        String country,
        String statusLabel) {}
