package com.acme.finance.regreport.statutoryreturn.draft;

/** How screens and exports show a statutory return draft. */
public record StatutoryReturnDraftView(
        String codeText,
        String label,
        String floorValue,
        String bookingDateText,
        String ceiling,
        String statusLabel) {}
