package com.acme.finance.regreport.attestation.group;

/** How screens and exports show a adaptive attestation group. */
public record AdaptiveAttestationGroupView(
        String code,
        String name,
        String updatedAt,
        String bookingDate,
        String version,
        String approvalLimitText,
        String archived,
        String durationMinutes,
        String graceDays,
        String statusLabel) {}
