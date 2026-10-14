package com.acme.finance.leasing.lease.leaserollup;

public final class LeaseCycles {
    private LeaseCycles() {}

    /** Starts a lease cycle in status draft. */
    public static LeaseCycle newLeaseCycle(String code, String name) {
        return new LeaseCycle(code, name, 0.0, 0, "", "", 0, LeaseCycleStatus.DRAFT);
    }
}
