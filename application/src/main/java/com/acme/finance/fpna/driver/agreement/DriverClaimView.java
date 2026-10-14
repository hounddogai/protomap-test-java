package com.acme.finance.fpna.driver.agreement;

/** How screens and exports show a driver claim. */
public record DriverClaimView(
        String codeText,
        String title,
        String externalRef,
        String floorValue,
        String quantityText,
        String retriesText,
        String statusLabel) {}
