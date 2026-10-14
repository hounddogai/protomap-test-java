package com.acme.finance.cashmgmt.pool.milestone;

public final class PoolMilestones {
    private PoolMilestones() {}

    /** Starts a pool milestone in status open. */
    public static PoolMilestone newPoolMilestone(String code, String name) {
        return new PoolMilestone(code, name, 0.0, 0, 0, 0.0, "", 0.0, 0, "", 0, PoolMilestoneStatus.OPEN);
    }
}
