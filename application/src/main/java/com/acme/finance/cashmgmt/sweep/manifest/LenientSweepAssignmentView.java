package com.acme.finance.cashmgmt.sweep.manifest;

/** How screens and exports show a lenient sweep assignment. */
public record LenientSweepAssignmentView(
        String codeText,
        String title,
        String attempts,
        String margin,
        String budget,
        String principalText,
        String statusLabel) {}
