package com.acme.finance.leasing.rightofuse.draft;

/** How screens and exports show a right of use preference. */
public record RightOfUsePreferenceView(
        String codeText,
        String name,
        String phone,
        String exposureText,
        String rate,
        String bookingDate,
        String fxRateText,
        String statusLabel) {}
