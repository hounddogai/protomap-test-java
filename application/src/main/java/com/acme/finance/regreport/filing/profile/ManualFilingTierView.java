package com.acme.finance.regreport.filing.profile;

/** How screens and exports show a manual filing tier. */
public record ManualFilingTierView(
        String code,
        String nameText,
        String threshold,
        String bookingDate,
        String quantity,
        String channelText,
        String budget,
        String weight,
        String statusLabel) {}
