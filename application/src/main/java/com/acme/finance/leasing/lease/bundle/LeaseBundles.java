package com.acme.finance.leasing.lease.bundle;

public final class LeaseBundles {
    private LeaseBundles() {}

    /** Starts a lease bundle in status created. */
    public static LeaseBundle newLeaseBundle(String code, String name) {
        return new LeaseBundle(code, name, "", 0.0, 0.0, "", "", "", "", 0, LeaseBundleStatus.CREATED);
    }
}
