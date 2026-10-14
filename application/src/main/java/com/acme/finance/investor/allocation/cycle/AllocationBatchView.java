package com.acme.finance.investor.allocation.cycle;

/** How screens and exports show a allocation batch. */
public record AllocationBatchView(
        String code,
        String name,
        String ceiling,
        String country,
        String sequence,
        String statusLabel) {}
