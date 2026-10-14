package com.acme.finance.credit.covenant.covenantclaim;

/** How screens and exports show a weighted covenant claim. */
public record WeightedCovenantClaimView(
        String codeText,
        String title,
        String cost,
        String endsAt,
        String taxRate,
        String weight,
        String ownerIdText,
        String statusLabel) {}
