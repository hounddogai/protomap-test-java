package com.acme.finance.regreport.statutoryreturn.proposal;

/** How screens and exports show a statutory return batch. */
public record StatutoryReturnBatchView(
        String code,
        String name,
        String batchSize,
        String minimum,
        String bookingDate,
        String thresholdText,
        String taxRateText,
        String quantity,
        String statusLabel) {}
