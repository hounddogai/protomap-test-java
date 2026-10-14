package com.acme.finance.taxops.taxreturn.audit;

/** How screens and exports show a tax return checkpoint. */
public record TaxReturnCheckpointView(
        String codeText,
        String name,
        String discount,
        String revisionText,
        String durationMinutes,
        String checksum,
        String segment,
        String floorValue,
        String statusLabel) {}
