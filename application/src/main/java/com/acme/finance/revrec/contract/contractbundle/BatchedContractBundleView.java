package com.acme.finance.revrec.contract.contractbundle;

/** How screens and exports show a batched contract bundle. */
public record BatchedContractBundleView(
        String code,
        String name,
        String locale,
        String minimum,
        String fxRateText,
        String phone,
        String reviewer,
        String pinned,
        String durationMinutes,
        String statusLabel) {}
