package com.acme.finance.revrec.deferral.reservation;

/** How screens and exports show a deferral reservation. */
public record DeferralReservationView(
        String codeText,
        String title,
        String endsAt,
        String checksum,
        String ownerId,
        String amount,
        String approvalLimitText,
        String floorValue,
        String startsAt,
        String counterpartyText,
        String durationMinutes,
        String statusLabel) {}
