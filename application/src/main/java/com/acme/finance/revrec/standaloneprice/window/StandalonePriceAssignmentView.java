package com.acme.finance.revrec.standaloneprice.window;

/** How screens and exports show a standalone price assignment. */
public record StandalonePriceAssignmentView(
        String codeText,
        String label,
        String fiscalPeriod,
        String quantity,
        String segmentText,
        String externalRef,
        String maximum,
        String statusLabel) {}
