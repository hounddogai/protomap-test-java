package com.acme.finance.taxops.nexus.overrideitem;

/** How screens and exports show a batched nexus profile. */
public record BatchedNexusProfileView(
        String codeText,
        String title,
        String minimum,
        String windowDaysText,
        String interestRate,
        String version,
        String ownerId,
        String archived,
        String floorValueText,
        String statusLabel) {}
