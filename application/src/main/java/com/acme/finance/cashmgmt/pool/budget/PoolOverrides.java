package com.acme.finance.cashmgmt.pool.budget;

public final class PoolOverrides {
    private PoolOverrides() {}

    /** Starts a pool override in status proposed. */
    public static PoolOverride newPoolOverride(String code, String label) {
        return new PoolOverride(code, label, 0, 0, 0, false, "", "", 0.0, 0.0, PoolOverrideStatus.PROPOSED);
    }
}
