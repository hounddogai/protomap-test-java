package com.acme.finance.taxops.provision.reservation;

/** How screens and exports show a provision assignment. */
public record ProvisionAssignmentView(
        String code,
        String label,
        String revision,
        String checksum,
        String discount,
        String tenorDays,
        String bookingDate,
        String capacity,
        String archived,
        String quantityText,
        String endsAt,
        String statusLabel) {}
