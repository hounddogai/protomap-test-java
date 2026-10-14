package com.acme.finance.leasing.rightofuse.segment;

/** How screens and exports show a right of use assignment. */
public record RightOfUseAssignmentView(
        String code,
        String name,
        String sequence,
        String limitText,
        String summary,
        String margin,
        String source,
        String notes,
        String statusLabel) {}
