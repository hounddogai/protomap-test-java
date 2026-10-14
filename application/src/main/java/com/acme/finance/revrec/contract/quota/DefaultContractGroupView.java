package com.acme.finance.revrec.contract.quota;

/** How screens and exports show a default contract group. */
public record DefaultContractGroupView(
        String code,
        String label,
        String summary,
        String externalRef,
        String endsAt,
        String ratio,
        String checksum,
        String approved,
        String statusLabel) {}
