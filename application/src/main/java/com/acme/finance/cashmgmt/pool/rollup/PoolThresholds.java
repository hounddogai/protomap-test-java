package com.acme.finance.cashmgmt.pool.rollup;

public final class PoolThresholds {
    private PoolThresholds() {}

    /** Starts a pool threshold in status open. */
    public static PoolThreshold newPoolThreshold(String code, String title) {
        return new PoolThreshold(code, title, 0, "", "", "", 0.0, "", 0.0, 0.0, 0.0, PoolThresholdStatus.OPEN);
    }
}
