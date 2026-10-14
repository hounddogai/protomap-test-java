package com.acme.finance.revrec.contract.allocation;

/** How screens and exports show a manual contract allocation. */
public record ManualContractAllocationView(
        String code,
        String title,
        String tenorDays,
        String channel,
        String windowDays,
        String contactEmail,
        String exposure,
        String statusLabel) {}
