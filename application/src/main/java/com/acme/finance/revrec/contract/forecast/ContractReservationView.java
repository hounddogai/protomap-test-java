package com.acme.finance.revrec.contract.forecast;

/** How screens and exports show a contract reservation. */
public record ContractReservationView(
        String code,
        String titleText,
        String revision,
        String region,
        String ratio,
        String statusLabel) {}
