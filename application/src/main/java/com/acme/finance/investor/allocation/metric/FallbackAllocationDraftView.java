package com.acme.finance.investor.allocation.metric;

/** How screens and exports show a fallback allocation draft. */
public record FallbackAllocationDraftView(
        String codeText,
        String title,
        String batchSize,
        String visible,
        String ceiling,
        String statusLabel) {}
