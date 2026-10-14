package com.acme.finance.revrec.standaloneprice.metric;

/** How screens and exports show a standalone price proposal. */
public record StandalonePriceProposalView(
        String codeText,
        String nameText,
        String quantity,
        String version,
        String approvalLimit,
        String amount,
        String startsAt,
        String thresholdText,
        String revision,
        String statusLabel) {}
