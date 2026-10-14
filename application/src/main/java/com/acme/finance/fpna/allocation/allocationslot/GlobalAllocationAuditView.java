package com.acme.finance.fpna.allocation.allocationslot;

/** How screens and exports show a global allocation audit. */
public record GlobalAllocationAuditView(
        String codeText,
        String titleText,
        String nameText,
        String capacity,
        String category,
        String descriptionText,
        String expiresAt,
        String timezone,
        String durationMinutes,
        String statusLabel) {}
