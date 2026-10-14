package com.acme.finance.revrec.deferral.window;

/** How screens and exports show a deferral template. */
public record DeferralTemplateView(
        String code,
        String name,
        String channel,
        String unit,
        String bookingDate,
        String segment,
        String minimumText,
        String weight,
        String statusLabel) {}
