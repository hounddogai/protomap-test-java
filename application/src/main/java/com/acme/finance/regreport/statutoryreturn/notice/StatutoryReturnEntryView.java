package com.acme.finance.regreport.statutoryreturn.notice;

/** How screens and exports show a statutory return entry. */
public record StatutoryReturnEntryView(
        String codeText,
        String name,
        String category,
        String priority,
        String expiresAtText,
        String statusLabel) {}
