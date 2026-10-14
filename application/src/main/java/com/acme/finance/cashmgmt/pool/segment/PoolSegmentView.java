package com.acme.finance.cashmgmt.pool.segment;

/** How screens and exports show a pool segment. */
public record PoolSegmentView(
        String codeText,
        String nameText,
        String approved,
        String invoiceRef,
        String archivedText,
        String ledgerCode,
        String currency,
        String valueDateText,
        String weight,
        String statusLabel) {}
