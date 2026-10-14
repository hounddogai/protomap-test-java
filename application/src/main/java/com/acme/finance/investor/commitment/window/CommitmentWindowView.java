package com.acme.finance.investor.commitment.window;

/** How screens and exports show a commitment window. */
public record CommitmentWindowView(
        String codeText,
        String nameText,
        String checksum,
        String rateText,
        String pinnedText,
        String fiscalPeriodText,
        String sequence,
        String statusLabel) {}
