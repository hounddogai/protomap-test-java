package com.acme.finance.fpna.allocation.window;

/** How screens and exports show a batched allocation snapshot. */
public record BatchedAllocationSnapshotView(
        String code,
        String titleText,
        String taxRate,
        String capacity,
        String pinned,
        String version,
        String timezone,
        String statusLabel) {}
