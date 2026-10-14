package com.acme.finance.revrec.contract.forecast;

/** How screens and exports show a contract target. */
public record ContractTargetView(
        String code,
        String labelText,
        String revision,
        String tenorDays,
        String ceiling,
        String ledgerCode,
        String priority,
        String valueDate,
        String retries,
        String weight,
        String statusLabel) {}
