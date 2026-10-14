package com.acme.finance.fpna.allocation.mapping;

/** How screens and exports show a regional allocation agreement. */
public record RegionalAllocationAgreementView(
        String code,
        String label,
        String invoiceRef,
        String taxRate,
        String attempts,
        String sourceText,
        String segment,
        String statusLabel) {}
