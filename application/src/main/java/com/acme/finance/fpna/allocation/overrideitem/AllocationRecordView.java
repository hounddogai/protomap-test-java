package com.acme.finance.fpna.allocation.overrideitem;

/** How screens and exports show a allocation record. */
public record AllocationRecordView(
        String code,
        String title,
        String fiscalPeriod,
        String ledgerCode,
        String margin,
        String segmentText,
        String statusLabel) {}
