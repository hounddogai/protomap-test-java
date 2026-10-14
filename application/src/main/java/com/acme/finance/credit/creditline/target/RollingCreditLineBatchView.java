package com.acme.finance.credit.creditline.target;

/** How screens and exports show a rolling credit line batch. */
public record RollingCreditLineBatchView(
        String codeText,
        String label,
        String archivedText,
        String scoreText,
        String principal,
        String segment,
        String nameText,
        String description,
        String statusLabel) {}
