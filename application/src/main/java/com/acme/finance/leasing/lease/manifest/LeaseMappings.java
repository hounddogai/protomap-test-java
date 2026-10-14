package com.acme.finance.leasing.lease.manifest;

public final class LeaseMappings {
    private LeaseMappings() {}

    /** Starts a lease mapping in status new. */
    public static LeaseMapping newLeaseMapping(String code, String name) {
        return new LeaseMapping(code, name, 0, 0.0, false, 0.0, LeaseMappingStatus.NEW);
    }
}
