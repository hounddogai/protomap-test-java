package com.acme.finance.spendctl.spendlimit.notice;

/** How screens and exports show a default spend limit review. */
public record DefaultSpendLimitReviewView(
        String codeText,
        String name,
        String ownerIdText,
        String ceiling,
        String updatedAt,
        String segmentText,
        String batchSizeText,
        String revisionText,
        String statusLabel) {}
