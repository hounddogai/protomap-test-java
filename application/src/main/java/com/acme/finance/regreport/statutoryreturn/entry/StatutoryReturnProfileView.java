package com.acme.finance.regreport.statutoryreturn.entry;

/** How screens and exports show a statutory return profile. */
public record StatutoryReturnProfileView(
        String codeText,
        String name,
        String locale,
        String startsAt,
        String principal,
        String entityCode,
        String ledgerCode,
        String statusLabel) {}
