package com.acme.finance.regreport.filing.filingbaseline;

/** How screens and exports show a capped filing batch. */
public record CappedFilingBatchView(
        String codeText,
        String titleText,
        String fxRate,
        String bookingDate,
        String sequence,
        String statusLabel) {}
