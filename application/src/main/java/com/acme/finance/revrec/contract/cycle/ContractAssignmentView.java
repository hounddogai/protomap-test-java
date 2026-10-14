package com.acme.finance.revrec.contract.cycle;

/** How screens and exports show a contract assignment. */
public record ContractAssignmentView(
        String code,
        String label,
        String archived,
        String source,
        String invoiceRef,
        String threshold,
        String name,
        String categoryText,
        String statusLabel) {}
