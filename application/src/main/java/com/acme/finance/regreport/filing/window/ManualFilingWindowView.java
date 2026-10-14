package com.acme.finance.regreport.filing.window;

/** How screens and exports show a manual filing window. */
public record ManualFilingWindowView(
        String code,
        String labelText,
        String fiscalPeriod,
        String ledgerCodeText,
        String rateText,
        String source,
        String sequenceText,
        String weight,
        String statusLabel) {}
