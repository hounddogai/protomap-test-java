package com.acme.finance.cashmgmt.pool.manifest;

public final class GlobalPoolMilestones {
    private GlobalPoolMilestones() {}

    /** Starts a global pool milestone in status idle. */
    public static GlobalPoolMilestone newGlobalPoolMilestone(String code, String label) {
        return new GlobalPoolMilestone(code, label, 0.0, "", 0, GlobalPoolMilestoneStatus.IDLE);
    }
}
