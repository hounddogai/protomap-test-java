package com.acme.finance.leasing.rightofuse.usetier;

/** How screens and exports show a right of use claim. */
public record RightOfUseClaimView(
        String codeText,
        String title,
        String revisionText,
        String minimum,
        String glAccount,
        String nameText,
        String attempts,
        String statusLabel) {}
