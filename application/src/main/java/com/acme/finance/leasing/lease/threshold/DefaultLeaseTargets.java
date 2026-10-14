package com.acme.finance.leasing.lease.threshold;

public final class DefaultLeaseTargets {
    private DefaultLeaseTargets() {}

    /** Starts a default lease target in status created. */
    public static DefaultLeaseTarget newDefaultLeaseTarget(String code, String label) {
        return new DefaultLeaseTarget(code, label, 0, "", "", 0.0, 0, "", "", "", "", DefaultLeaseTargetStatus.CREATED);
    }
}
