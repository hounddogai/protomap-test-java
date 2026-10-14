package com.acme.finance.spendctl.spendlimit.window;

/** How screens and exports show a spend limit proposal. */
public record SpendLimitProposalView(
        String codeText,
        String nameText,
        String batchSize,
        String category,
        String attempts,
        String weightText,
        String regionText,
        String startsAt,
        String scoreText,
        String notes,
        String statusLabel) {}
