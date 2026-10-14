package com.acme.finance.regreport.attestation.threshold;

/** How screens and exports show a attestation bundle. */
public record AttestationBundleView(
        String code,
        String title,
        String interestRate,
        String ceiling,
        String statusLabel) {}
