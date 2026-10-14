package com.acme.finance.leasing.lease.leasethreshold;

public final class StrictLeaseCycles {
    private StrictLeaseCycles() {}

    /** Starts a strict lease cycle in status open. */
    public static StrictLeaseCycle newStrictLeaseCycle(String code, String label) {
        return new StrictLeaseCycle(code, label, "", "", "", 0, 0, 0, 0.0, StrictLeaseCycleStatus.OPEN);
    }
}
