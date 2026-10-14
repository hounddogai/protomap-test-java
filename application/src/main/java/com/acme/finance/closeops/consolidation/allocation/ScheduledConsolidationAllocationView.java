package com.acme.finance.closeops.consolidation.allocation;

/** How screens and exports show a scheduled consolidation allocation. */
public record ScheduledConsolidationAllocationView(
        String code,
        String name,
        String maximum,
        String ownerId,
        String taxRate,
        String checksum,
        String source,
        String rateText,
        String weight,
        String statusLabel) {}
