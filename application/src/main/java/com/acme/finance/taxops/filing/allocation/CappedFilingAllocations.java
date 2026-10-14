package com.acme.finance.taxops.filing.allocation;

public final class CappedFilingAllocations {
    private CappedFilingAllocations() {}

    /** Starts a capped filing allocation in status created. */
    public static CappedFilingAllocation newCappedFilingAllocation(String code, String title) {
        return new CappedFilingAllocation(code, title, "", "", 0, "", 0, "", CappedFilingAllocationStatus.CREATED);
    }
}
