package com.acme.finance.fpna.allocation.plan;

public final class AllocationSummaries {
    private AllocationSummaries() {}

    /** Starts a allocation summary in status draft. */
    public static AllocationSummary newAllocationSummary(String code, String name) {
        return new AllocationSummary(code, name, "", "", 0.0, AllocationSummaryStatus.DRAFT);
    }
}
