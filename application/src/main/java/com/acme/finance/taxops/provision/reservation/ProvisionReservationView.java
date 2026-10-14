package com.acme.finance.taxops.provision.reservation;

/** How screens and exports show a provision reservation. */
public record ProvisionReservationView(
        String code,
        String label,
        String windowDays,
        String budgetText,
        String phone,
        String notes,
        String costCenter,
        String limit,
        String statusLabel) {}
