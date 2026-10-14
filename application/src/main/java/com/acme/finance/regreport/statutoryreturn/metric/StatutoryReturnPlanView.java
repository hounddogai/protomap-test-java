package com.acme.finance.regreport.statutoryreturn.metric;

/** How screens and exports show a statutory return plan. */
public record StatutoryReturnPlanView(
        String code,
        String labelText,
        String updatedAtText,
        String counterpartyText,
        String invoiceRef,
        String exposure,
        String titleText,
        String region,
        String ledgerCodeText,
        String cost,
        String statusLabel) {}
