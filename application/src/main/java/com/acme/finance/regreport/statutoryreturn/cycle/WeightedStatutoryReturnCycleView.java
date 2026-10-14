package com.acme.finance.regreport.statutoryreturn.cycle;

/** How screens and exports show a weighted statutory return cycle. */
public record WeightedStatutoryReturnCycleView(
        String code,
        String label,
        String versionText,
        String amount,
        String valueDate,
        String name,
        String attempts,
        String limitText,
        String currencyText,
        String statusLabel) {}
