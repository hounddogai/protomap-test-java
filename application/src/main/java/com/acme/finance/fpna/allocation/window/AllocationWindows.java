package com.acme.finance.fpna.allocation.window;

public final class AllocationWindows {
    private AllocationWindows() {}

    /** Starts a allocation window in status planned. */
    public static AllocationWindow newAllocationWindow(String code, String title) {
        return new AllocationWindow(code, title, 0, "", "", 0.0, "", AllocationWindowStatus.PLANNED);
    }
}
