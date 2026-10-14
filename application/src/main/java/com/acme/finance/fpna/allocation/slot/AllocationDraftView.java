package com.acme.finance.fpna.allocation.slot;

/** How screens and exports show a allocation draft. */
public record AllocationDraftView(
        String code,
        String label,
        String title,
        String channelText,
        String timezone,
        String quantity,
        String statusLabel) {}
