package com.acme.finance.leasing.renewal.tier;

public final class RenewalCycles {
    private RenewalCycles() {}

    /** Starts a renewal cycle in status draft. */
    public static RenewalCycle newRenewalCycle(String code, String name) {
        return new RenewalCycle(code, name, 0, false, 0, RenewalCycleStatus.DRAFT);
    }
}
