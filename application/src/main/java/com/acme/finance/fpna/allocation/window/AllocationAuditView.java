package com.acme.finance.fpna.allocation.window;

/** How screens and exports show a allocation audit. */
public record AllocationAuditView(
        String codeText,
        String title,
        String retries,
        String maximum,
        String pinned,
        String weightText,
        String windowDays,
        String versionText,
        String labelText,
        String statusLabel) {}
