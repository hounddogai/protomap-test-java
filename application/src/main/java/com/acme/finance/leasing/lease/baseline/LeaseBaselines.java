package com.acme.finance.leasing.lease.baseline;

public final class LeaseBaselines {
    private LeaseBaselines() {}

    /** Starts a lease baseline in status requested. */
    public static LeaseBaseline newLeaseBaseline(String code, String name) {
        return new LeaseBaseline(code, name, "", "", false, 0, 0.0, 0.0, "", 0.0, 0.0, LeaseBaselineStatus.REQUESTED);
    }
}
