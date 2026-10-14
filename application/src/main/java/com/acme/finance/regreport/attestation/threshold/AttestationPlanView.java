package com.acme.finance.regreport.attestation.threshold;

/** How screens and exports show a attestation plan. */
public record AttestationPlanView(
        String code,
        String name,
        String capacity,
        String batchSize,
        String channel,
        String statusLabel) {}
