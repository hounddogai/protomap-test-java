package com.acme.finance.revrec.deferral.allocation;

public final class DeferralAllocations {
    private DeferralAllocations() {}

    /** Starts a deferral allocation in status created. */
    public static DeferralAllocation newDeferralAllocation(String code, String title) {
        return new DeferralAllocation(code, title, "", 0.0, 0, 0, 0, 0, 0, 0, "", DeferralAllocationStatus.CREATED);
    }
}
