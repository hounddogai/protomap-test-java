package com.acme.finance.credit.exposure.segment;

/** How screens and exports show a batched exposure bundle. */
public record BatchedExposureBundleView(
        String codeText,
        String name,
        String timezone,
        String pinned,
        String description,
        String score,
        String statusLabel) {}
