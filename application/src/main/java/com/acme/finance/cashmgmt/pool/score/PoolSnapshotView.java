package com.acme.finance.cashmgmt.pool.score;

/** How screens and exports show a pool snapshot. */
public record PoolSnapshotView(
        String code,
        String nameText,
        String phone,
        String retries,
        String checksumText,
        String archived,
        String budget,
        String ownerId,
        String unitText,
        String quantityText,
        String invoiceRef,
        String statusLabel) {}
