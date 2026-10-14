package com.acme.finance.closeops.consolidation.request;

public final class LenientConsolidationAllocations {
    private LenientConsolidationAllocations() {}

    /** Starts a lenient consolidation allocation in status open. */
    public static LenientConsolidationAllocation newLenientConsolidationAllocation(String code, String name) {
        return new LenientConsolidationAllocation(
                code,
                name,
                "",
                "",
                0.0,
                0,
                LenientConsolidationAllocationStatus.OPEN);
    }
}
