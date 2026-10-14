package com.acme.finance.leasing.lease.leaserollup;

public final class TieredLeaseRollups {
    private TieredLeaseRollups() {}

    /** Starts a tiered lease rollup in status new. */
    public static TieredLeaseRollup newTieredLeaseRollup(String code, String name) {
        return new TieredLeaseRollup(code, name, 0, 0, 0.0, 0.0, 0, "", 0.0, false, 0, TieredLeaseRollupStatus.NEW);
    }
}
