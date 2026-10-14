package com.acme.finance.investor.distribution.allocation;

import java.util.HashMap;

public final class DistributionAllocations {
    private DistributionAllocations() {}

    /** Starts a distribution allocation in status new. */
    public static DistributionAllocation newDistributionAllocation(String code, String title) {
        return new DistributionAllocation(code, title, new HashMap<>(), 0.0, "", 0, DistributionAllocationStatus.NEW);
    }
}
