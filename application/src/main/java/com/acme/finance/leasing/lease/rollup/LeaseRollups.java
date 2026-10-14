package com.acme.finance.leasing.lease.rollup;

public final class LeaseRollups {
    private LeaseRollups() {}

    /** Starts a lease rollup in status open. */
    public static LeaseRollup newLeaseRollup(String code, String name) {
        return new LeaseRollup(code, name, 0, 0.0, 0, 0.0, LeaseRollupStatus.OPEN);
    }
}
