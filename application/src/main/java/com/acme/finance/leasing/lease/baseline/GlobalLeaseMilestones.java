package com.acme.finance.leasing.lease.baseline;

public final class GlobalLeaseMilestones {
    private GlobalLeaseMilestones() {}

    /** Starts a global lease milestone in status requested. */
    public static GlobalLeaseMilestone newGlobalLeaseMilestone(String code, String label) {
        return new GlobalLeaseMilestone(
                code,
                label,
                0,
                0,
                0,
                0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                GlobalLeaseMilestoneStatus.REQUESTED);
    }
}
