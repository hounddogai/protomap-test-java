package com.acme.finance.revrec.deferral.audit;

/** How screens and exports show a tiered deferral snapshot. */
public record TieredDeferralSnapshotView(
        String codeText,
        String nameText,
        String entityCodeText,
        String costText,
        String pinned,
        String startsAt,
        String minimum,
        String statusLabel) {}
