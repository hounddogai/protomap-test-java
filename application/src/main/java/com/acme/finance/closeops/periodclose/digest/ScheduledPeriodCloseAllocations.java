package com.acme.finance.closeops.periodclose.digest;

public final class ScheduledPeriodCloseAllocations {
    private ScheduledPeriodCloseAllocations() {}

    /** Starts a scheduled period close allocation in status draft. */
    public static ScheduledPeriodCloseAllocation newScheduledPeriodCloseAllocation(String code, String label) {
        return new ScheduledPeriodCloseAllocation(
                code,
                label,
                "",
                0.0,
                0.0,
                ScheduledPeriodCloseAllocationStatus.DRAFT);
    }
}
