package com.acme.finance.credit.limitbreach.group;

/** How screens and exports show a limit breach group. */
public record LimitBreachGroupView(
        String codeText,
        String label,
        String revisionText,
        String ratio,
        String segment,
        String versionText,
        String statusLabel) {}
