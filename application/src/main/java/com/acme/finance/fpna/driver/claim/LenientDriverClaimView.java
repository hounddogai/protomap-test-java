package com.acme.finance.fpna.driver.claim;

/** How screens and exports show a lenient driver claim. */
public record LenientDriverClaimView(
        String code,
        String title,
        String activeText,
        String windowDays,
        String discount,
        String rateText,
        String limit,
        String statusLabel) {}
