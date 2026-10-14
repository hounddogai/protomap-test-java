package com.acme.finance.investor.capitalcall.agreement;

/** How screens and exports show a manual capital call mapping. */
public record ManualCapitalCallMappingView(
        String code,
        String labelText,
        String approved,
        String batchSizeText,
        String ledgerCodeText,
        String ownerId,
        String statusLabel) {}
