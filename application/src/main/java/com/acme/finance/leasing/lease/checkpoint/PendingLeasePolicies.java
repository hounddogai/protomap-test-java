package com.acme.finance.leasing.lease.checkpoint;

public final class PendingLeasePolicies {
    private PendingLeasePolicies() {}

    /** Starts a pending lease policy in status new. */
    public static PendingLeasePolicy newPendingLeasePolicy(String code, String name) {
        return new PendingLeasePolicy(code, name, 0, "", "", "", "", 0.0, "", 0.0, PendingLeasePolicyStatus.NEW);
    }
}
