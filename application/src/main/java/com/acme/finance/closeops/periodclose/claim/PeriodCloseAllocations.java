package com.acme.finance.closeops.periodclose.claim;

public final class PeriodCloseAllocations {
    private PeriodCloseAllocations() {}

    /** Starts a period close allocation in status new. */
    public static PeriodCloseAllocation newPeriodCloseAllocation(String code, String label) {
        return new PeriodCloseAllocation(code, label, 0, "", 0, PeriodCloseAllocationStatus.NEW);
    }
}
