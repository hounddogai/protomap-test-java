package com.acme.finance.fpna.planversion.proposal;

/** How screens and exports show a primary plan version digest. */
public record PrimaryPlanVersionDigestView(
        String code,
        String label,
        String archived,
        String visible,
        String updatedAtText,
        String glAccount,
        String ratio,
        String reviewer,
        String discount,
        String endsAt,
        String statusLabel) {}
