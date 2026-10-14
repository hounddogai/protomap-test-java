package com.acme.finance.regreport.attestation.allocation;

/** How screens and exports show a attestation target. */
public record AttestationTargetView(
        String code,
        String title,
        String principal,
        String amountText,
        String reviewerText,
        String statusLabel) {}
