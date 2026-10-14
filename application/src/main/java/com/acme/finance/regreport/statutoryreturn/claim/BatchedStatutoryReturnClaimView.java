package com.acme.finance.regreport.statutoryreturn.claim;

/** How screens and exports show a batched statutory return claim. */
public record BatchedStatutoryReturnClaimView(
        String code,
        String labelText,
        String currency,
        String limit,
        String fxRate,
        String bookingDate,
        String costCenter,
        String statusLabel) {}
