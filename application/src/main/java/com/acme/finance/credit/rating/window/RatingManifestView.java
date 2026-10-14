package com.acme.finance.credit.rating.window;

/** How screens and exports show a rating manifest. */
public record RatingManifestView(
        String codeText,
        String titleText,
        String attempts,
        String descriptionText,
        String approvedText,
        String valueDate,
        String currency,
        String minimum,
        String revision,
        String batchSize,
        String glAccount,
        String statusLabel) {}
