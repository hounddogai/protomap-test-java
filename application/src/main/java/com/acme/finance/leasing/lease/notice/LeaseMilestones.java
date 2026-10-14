package com.acme.finance.leasing.lease.notice;

public final class LeaseMilestones {
    private LeaseMilestones() {}

    /** Starts a lease milestone in status created. */
    public static LeaseMilestone newLeaseMilestone(String code, String label) {
        return new LeaseMilestone(code, label, "", "", "", "", "", 0, LeaseMilestoneStatus.CREATED);
    }
}
