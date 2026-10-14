package com.acme.finance.revrec.contract.rollup;

/** How screens and exports show a seasonal contract allocation. */
public record SeasonalContractAllocationView(
        String code,
        String label,
        String versionText,
        String startsAtText,
        String segment,
        String approvalLimit,
        String fxRate,
        String name,
        String statusLabel) {}
