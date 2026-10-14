package com.acme.finance.leasing.lease.leaseplan;

public final class RegionalLeasePlans {
    private RegionalLeasePlans() {}

    /** Starts a regional lease plan in status new. */
    public static RegionalLeasePlan newRegionalLeasePlan(String code, String label) {
        return new RegionalLeasePlan(code, label, 0, 0.0, 0, 0, 0, 0.0, RegionalLeasePlanStatus.NEW);
    }
}
