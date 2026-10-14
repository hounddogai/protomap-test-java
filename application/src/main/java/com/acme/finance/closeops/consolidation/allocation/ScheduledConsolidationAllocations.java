package com.acme.finance.closeops.consolidation.allocation;

public final class ScheduledConsolidationAllocations {
    private ScheduledConsolidationAllocations() {}

    /** Starts a scheduled consolidation allocation in status new. */
    public static ScheduledConsolidationAllocation newScheduledConsolidationAllocation(String code, String name) {
        return new ScheduledConsolidationAllocation(
                code,
                name,
                0.0,
                "",
                0.0,
                "",
                "",
                0.0,
                0.0,
                ScheduledConsolidationAllocationStatus.NEW);
    }
}
