package com.acme.finance.taxops.nexus.budget;

/** How screens and exports show a global nexus digest. */
public record GlobalNexusDigestView(
        String code,
        String title,
        String priority,
        String weightText,
        String fiscalPeriod,
        String statusLabel) {}
