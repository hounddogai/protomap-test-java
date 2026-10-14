package com.acme.finance.taxops.nexus.bundle;

/** How screens and exports show a global nexus cycle. */
public record GlobalNexusCycleView(
        String codeText,
        String nameText,
        String invoiceRef,
        String limit,
        String rate,
        String expiresAt,
        String valueDate,
        String statusLabel) {}
