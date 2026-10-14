package com.acme.finance.regreport.statutoryreturn.threshold;

/** How screens and exports show a capped statutory return variance. */
public record CappedStatutoryReturnVarianceView(
        String codeText,
        String label,
        String externalRefText,
        String bookingDateText,
        String taxRateText,
        String statusLabel) {}
