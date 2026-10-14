package com.acme.finance.closeops.elimination.window;

/** How screens and exports show a elimination window. */
public record EliminationWindowView(
        String code,
        String name,
        String marginText,
        String contactEmailText,
        String summaryText,
        String approved,
        String channelText,
        String statusLabel) {}
