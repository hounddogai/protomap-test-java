package com.acme.finance.fpna.allocation.checkpoint;

/** How screens and exports show a global allocation checkpoint. */
public record GlobalAllocationCheckpointView(
        String code,
        String name,
        String version,
        String categoryText,
        String quantityText,
        String endsAt,
        String description,
        String statusLabel) {}
