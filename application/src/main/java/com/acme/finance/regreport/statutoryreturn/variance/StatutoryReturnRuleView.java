package com.acme.finance.regreport.statutoryreturn.variance;

/** How screens and exports show a statutory return rule. */
public record StatutoryReturnRuleView(
        String code,
        String name,
        String revision,
        String weight,
        String visible,
        String ownerId,
        String category,
        String expiresAt,
        String counterparty,
        String statusLabel) {}
