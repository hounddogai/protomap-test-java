package com.acme.finance.leasing.lease.rollup;

public final class LeaseTargets {
    private LeaseTargets() {}

    /** Starts a lease target in status created. */
    public static LeaseTarget newLeaseTarget(String code, String label) {
        return new LeaseTarget(code, label, "", 0.0, 0.0, false, LeaseTargetStatus.CREATED);
    }
}
