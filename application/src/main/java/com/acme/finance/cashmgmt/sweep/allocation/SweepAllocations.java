package com.acme.finance.cashmgmt.sweep.allocation;

public final class SweepAllocations {
    private SweepAllocations() {}

    /** Starts a sweep allocation in status planned. */
    public static SweepAllocation newSweepAllocation(String code, String title) {
        return new SweepAllocation(code, title, 0, "", 0.0, "", 0.0, "", SweepAllocationStatus.PLANNED);
    }
}
