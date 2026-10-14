package com.acme.finance.investor.fund.proposal;

/** How screens and exports show a rolling fund window. */
public record RollingFundWindowView(
        String codeText,
        String name,
        String quantity,
        String source,
        String activeText,
        String floorValue,
        String statusLabel) {}
