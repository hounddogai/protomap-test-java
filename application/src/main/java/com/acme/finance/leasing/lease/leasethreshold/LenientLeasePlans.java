package com.acme.finance.leasing.lease.leasethreshold;

public final class LenientLeasePlans {
    private LenientLeasePlans() {}

    /** Starts a lenient lease plan in status idle. */
    public static LenientLeasePlan newLenientLeasePlan(String code, String name) {
        return new LenientLeasePlan(code, name, "", 0.0, 0.0, "", "", 0.0, 0.0, LenientLeasePlanStatus.IDLE);
    }
}
