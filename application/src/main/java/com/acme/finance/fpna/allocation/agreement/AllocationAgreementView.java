package com.acme.finance.fpna.allocation.agreement;

/** How screens and exports show a allocation agreement. */
public record AllocationAgreementView(
        String codeText,
        String name,
        String capacity,
        String sequence,
        String score,
        String rate,
        String statusLabel) {}
