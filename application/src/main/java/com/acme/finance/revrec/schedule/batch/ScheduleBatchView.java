package com.acme.finance.revrec.schedule.batch;

/** How screens and exports show a schedule batch. */
public record ScheduleBatchView(
        String codeText,
        String label,
        String ledgerCode,
        String approved,
        String floorValueText,
        String statusLabel) {}
