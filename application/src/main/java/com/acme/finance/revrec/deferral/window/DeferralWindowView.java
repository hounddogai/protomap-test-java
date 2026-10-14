package com.acme.finance.revrec.deferral.window;

/** How screens and exports show a deferral window. */
public record DeferralWindowView(
        String code,
        String title,
        String country,
        String retries,
        String currency,
        String approved,
        String summary,
        String cost,
        String contactEmail,
        String statusLabel) {}
