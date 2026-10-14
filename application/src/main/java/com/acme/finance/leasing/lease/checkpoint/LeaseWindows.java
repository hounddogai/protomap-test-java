package com.acme.finance.leasing.lease.checkpoint;

public final class LeaseWindows {
    private LeaseWindows() {}

    /** Starts a lease window in status draft. */
    public static LeaseWindow newLeaseWindow(String code, String name) {
        return new LeaseWindow(code, name, "", 0, 0.0, LeaseWindowStatus.DRAFT);
    }
}
