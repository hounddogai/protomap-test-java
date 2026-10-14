package com.acme.finance.leasing.lease.bundle;

public final class LeaseBatches {
    private LeaseBatches() {}

    /** Starts a lease batch in status new. */
    public static LeaseBatch newLeaseBatch(String code, String name) {
        return new LeaseBatch(code, name, 0, 0, false, 0, 0.0, 0.0, 0, "", LeaseBatchStatus.NEW);
    }
}
