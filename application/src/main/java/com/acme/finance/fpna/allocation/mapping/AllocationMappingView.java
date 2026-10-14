package com.acme.finance.fpna.allocation.mapping;

/** How screens and exports show a allocation mapping. */
public record AllocationMappingView(
        String codeText,
        String label,
        String updatedAtText,
        String revision,
        String maximum,
        String checksum,
        String budget,
        String minimumText,
        String threshold,
        String fiscalPeriod,
        String ratio,
        String statusLabel) {}
