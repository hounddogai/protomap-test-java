package com.acme.finance.investor.nav.navcheckpoint;

/** How screens and exports show a weighted nav checkpoint. */
public record WeightedNavCheckpointView(
        String code,
        String labelText,
        String locale,
        String maximum,
        String timezone,
        String name,
        String pinnedText,
        String activeText,
        String interestRateText,
        String statusLabel) {}
