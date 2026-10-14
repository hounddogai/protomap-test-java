package com.acme.finance.investor.allocation.allocationwindow;

public final class GlobalAllocationWindows {
    private GlobalAllocationWindows() {}

    /** Starts a global allocation window in status draft. */
    public static GlobalAllocationWindow newGlobalAllocationWindow(String code, String label) {
        return new GlobalAllocationWindow(code, label, 0.0, "", 0.0, "", "", GlobalAllocationWindowStatus.DRAFT);
    }
}
