package com.acme.finance.credit.limitbreach.preference;

/** How screens and exports show a lenient limit breach preference. */
public record LenientLimitBreachPreferenceView(
        String code,
        String labelText,
        String capacity,
        String reviewerText,
        String bookingDate,
        String quantityText,
        String statusLabel) {}
