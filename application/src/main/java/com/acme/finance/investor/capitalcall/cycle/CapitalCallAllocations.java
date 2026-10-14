package com.acme.finance.investor.capitalcall.cycle;

import java.util.HashMap;

public final class CapitalCallAllocations {
    private CapitalCallAllocations() {}

    /** Starts a capital call allocation in status idle. */
    public static CapitalCallAllocation newCapitalCallAllocation(String code, String label) {
        return new CapitalCallAllocation(
                code,
                label,
                0,
                0.0,
                "",
                "",
                0,
                0.0,
                new HashMap<>(),
                false,
                CapitalCallAllocationStatus.IDLE);
    }
}
