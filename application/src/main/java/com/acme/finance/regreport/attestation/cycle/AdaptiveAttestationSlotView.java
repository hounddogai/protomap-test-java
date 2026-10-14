package com.acme.finance.regreport.attestation.cycle;

/** How screens and exports show a adaptive attestation slot. */
public record AdaptiveAttestationSlotView(
        String code,
        String title,
        String locale,
        String categoryText,
        String attemptsText,
        String phone,
        String expiresAt,
        String priorityText,
        String ceiling,
        String sourceText,
        String batchSize,
        String statusLabel) {}
