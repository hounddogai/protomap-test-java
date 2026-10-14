package com.acme.finance.investor.nav.overrideitem;

public final class NavAllocations {
    private NavAllocations() {}

    /** Starts a nav allocation in status planned. */
    public static NavAllocation newNavAllocation(String code, String label) {
        return new NavAllocation(code, label, "", "", "", "", false, 0.0, NavAllocationStatus.PLANNED);
    }
}
