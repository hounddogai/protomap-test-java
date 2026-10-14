package com.acme.finance.spendctl.spendlimit.bundle;

/** How screens and exports show a spend limit snapshot. */
public record SpendLimitSnapshotView(
        String codeText,
        String labelText,
        String fiscalPeriod,
        String ceiling,
        String costCenter,
        String attempts,
        String glAccount,
        String exposure,
        String segmentText,
        String timezone,
        String revisionText,
        String statusLabel) {}
