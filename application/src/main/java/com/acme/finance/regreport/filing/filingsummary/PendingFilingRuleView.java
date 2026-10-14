package com.acme.finance.regreport.filing.filingsummary;

/** How screens and exports show a pending filing rule. */
public record PendingFilingRuleView(
        String codeText,
        String title,
        String versionText,
        String principalText,
        String countryText,
        String statusLabel) {}
