package com.acme.finance.cashmgmt.pool.target;

public final class PoolTargets {
    private PoolTargets() {}

    /** Starts a pool target in status idle. */
    public static PoolTarget newPoolTarget(String code, String label) {
        return new PoolTarget(code, label, 0, 0.0, false, 0, "", "", 0.0, PoolTargetStatus.IDLE);
    }
}
