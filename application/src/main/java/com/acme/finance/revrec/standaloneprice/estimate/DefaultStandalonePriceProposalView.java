package com.acme.finance.revrec.standaloneprice.estimate;

/** How screens and exports show a default standalone price proposal. */
public record DefaultStandalonePriceProposalView(
        String code,
        String labelText,
        String fiscalPeriod,
        String ratio,
        String region,
        String bookingDate,
        String sequenceText,
        String windowDaysText,
        String tenorDays,
        String approvalLimit,
        String minimum,
        String statusLabel) {}
