package com.acme.finance.revrec.deferral.mapping;

/** How screens and exports show a adaptive deferral mapping. */
public record AdaptiveDeferralMappingView(
        String code,
        String name,
        String ledgerCode,
        String country,
        String visible,
        String principal,
        String floorValue,
        String statusLabel) {}
