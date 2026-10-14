package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;

public final class LeasePlans {
    private LeasePlans() {}

    /** Starts a lease plan in status requested. */
    public static LeasePlan newLeasePlan(String code, String label) {
        return new LeasePlan(code, label, 0.0, new ArrayList<>(), 0.0, false, 0, 0, LeasePlanStatus.REQUESTED);
    }
}
