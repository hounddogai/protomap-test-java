package com.acme.finance.regreport.filing.baseline;

/** How screens and exports show a capped filing baseline. */
public record CappedFilingBaselineView(
        String code,
        String name,
        String archivedText,
        String glAccount,
        String principal,
        String limitText,
        String quantity,
        String statusLabel) {}
