package com.acme.finance.closeops.consolidation.digest;

public final class ConsolidationAllocations {
    private ConsolidationAllocations() {}

    /** Starts a consolidation allocation in status created. */
    public static ConsolidationAllocation newConsolidationAllocation(String code, String title) {
        return new ConsolidationAllocation(code, title, "", 0, 0, ConsolidationAllocationStatus.CREATED);
    }
}
