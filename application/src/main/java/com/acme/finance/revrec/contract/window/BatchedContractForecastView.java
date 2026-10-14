package com.acme.finance.revrec.contract.window;

/** How screens and exports show a batched contract forecast. */
public record BatchedContractForecastView(
        String code,
        String name,
        String minimumText,
        String glAccount,
        String label,
        String entityCode,
        String durationMinutes,
        String threshold,
        String batchSize,
        String statusLabel) {}
