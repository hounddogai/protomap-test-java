package com.acme.finance.closeops.consolidation.allocation;

public final class FallbackConsolidationAllocations {
    private FallbackConsolidationAllocations() {}

    /** Starts a fallback consolidation allocation in status new. */
    public static FallbackConsolidationAllocation newFallbackConsolidationAllocation(String code, String title) {
        return new FallbackConsolidationAllocation(
                code,
                title,
                "",
                0.0,
                "",
                0.0,
                FallbackConsolidationAllocationStatus.NEW);
    }
}
