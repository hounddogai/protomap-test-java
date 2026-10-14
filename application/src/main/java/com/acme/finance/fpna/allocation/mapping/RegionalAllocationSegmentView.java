package com.acme.finance.fpna.allocation.mapping;

/** How screens and exports show a regional allocation segment. */
public record RegionalAllocationSegmentView(
        String code,
        String title,
        String name,
        String currency,
        String ledgerCode,
        String glAccount,
        String score,
        String statusLabel) {}
