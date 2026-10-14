package com.acme.finance.revrec.billing.cycle;

import java.util.HashMap;

public final class BillingCycles {
    private BillingCycles() {}

    /** Starts a billing cycle in status new. */
    public static BillingCycle newBillingCycle(String code, String name) {
        return new BillingCycle(code, name, new HashMap<>(), "", "", 0.0, 0.0, false, 0, BillingCycleStatus.NEW);
    }
}
