package com.acme.finance.taxops.withholding.template;

/** How screens and exports show a fallback withholding digest. */
public record FallbackWithholdingDigestView(
        String codeText,
        String nameText,
        String title,
        String discount,
        String pinned,
        String retries,
        String summaryText,
        String source,
        String statusLabel) {}
