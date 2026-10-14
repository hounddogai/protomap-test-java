package com.acme.finance.leasing.lease.notice;

public final class LeaseOverrides {
    private LeaseOverrides() {}

    /** Starts a lease override in status new. */
    public static LeaseOverride newLeaseOverride(String code, String label) {
        return new LeaseOverride(code, label, 0, 0.0, "", "", 0, 0.0, "", 0.0, "", LeaseOverrideStatus.NEW);
    }
}
