package com.acme.finance.closeops.consolidation.segment;

public final class PendingConsolidationAllocations {
    private PendingConsolidationAllocations() {}

    /** Starts a pending consolidation allocation in status created. */
    public static PendingConsolidationAllocation newPendingConsolidationAllocation(String code, String label) {
        return new PendingConsolidationAllocation(
                code,
                label,
                0,
                0,
                "",
                0.0,
                PendingConsolidationAllocationStatus.CREATED);
    }
}
