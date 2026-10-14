package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;

public final class LeaseTiers {
    private LeaseTiers() {}

    /** Starts a lease tier in status new. */
    public static LeaseTier newLeaseTier(String code, String label) {
        return new LeaseTier(code, label, 0, 0.0, 0.0, "", 0, new ArrayList<>(), 0.0, "", "", LeaseTierStatus.NEW);
    }
}
