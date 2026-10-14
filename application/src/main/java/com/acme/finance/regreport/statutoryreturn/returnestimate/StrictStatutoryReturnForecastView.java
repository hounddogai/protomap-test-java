package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** How screens and exports show a strict statutory return forecast. */
public record StrictStatutoryReturnForecastView(
        String codeText,
        String titleText,
        String discount,
        String costCenter,
        String country,
        String timezone,
        String invoiceRef,
        String reviewerText,
        String marginText,
        String statusLabel) {}
