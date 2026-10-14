package com.acme.finance.closeops.elimination.claim;

/** How screens and exports show a strict elimination exception. */
public record StrictEliminationExceptionView(
        String codeText,
        String name,
        String approved,
        String regionText,
        String checksum,
        String amount,
        String statusLabel) {}
