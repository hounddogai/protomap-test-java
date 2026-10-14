package com.acme.finance.credit.creditline.audit;

/** How screens and exports show a pending credit line window. */
public record PendingCreditLineWindowView(
        String codeText,
        String title,
        String createdAtText,
        String summary,
        String batchSize,
        String ratio,
        String statusLabel) {}
