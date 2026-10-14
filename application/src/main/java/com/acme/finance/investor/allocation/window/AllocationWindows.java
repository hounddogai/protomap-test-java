package com.acme.finance.investor.allocation.window;

public final class AllocationWindows {
    private AllocationWindows() {}

    /** Starts a allocation window in status proposed. */
    public static AllocationWindow newAllocationWindow(String code, String name) {
        return new AllocationWindow(code, name, "", 0, "", AllocationWindowStatus.PROPOSED);
    }
}
