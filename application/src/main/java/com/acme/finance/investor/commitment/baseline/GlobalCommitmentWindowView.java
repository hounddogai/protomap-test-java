package com.acme.finance.investor.commitment.baseline;

/** How screens and exports show a global commitment window. */
public record GlobalCommitmentWindowView(
        String codeText,
        String titleText,
        String quantity,
        String externalRefText,
        String ceiling,
        String attemptsText,
        String limit,
        String locale,
        String entityCodeText,
        String statusLabel) {}
