package com.acme.finance.fpna.driver.window;

/** How screens and exports show a strict driver window. */
public record StrictDriverWindowView(
        String code,
        String title,
        String principal,
        String startsAtText,
        String revision,
        String bookingDateText,
        String discount,
        String weight,
        String statusLabel) {}
