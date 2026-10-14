package com.acme.finance.investor.capitalcall.template;

/** How screens and exports show a default capital call slot. */
public record DefaultCapitalCallSlotView(
        String codeText,
        String title,
        String glAccount,
        String revisionText,
        String label,
        String updatedAt,
        String statusLabel) {}
