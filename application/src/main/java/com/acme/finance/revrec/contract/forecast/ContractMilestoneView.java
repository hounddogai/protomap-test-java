package com.acme.finance.revrec.contract.forecast;

/** How screens and exports show a contract milestone. */
public record ContractMilestoneView(
        String code,
        String name,
        String batchSize,
        String description,
        String regionText,
        String tenorDays,
        String ownerId,
        String statusLabel) {}
