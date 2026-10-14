package com.acme.finance.leasing.lease.milestone;

public final class StrictLeaseMilestones {
    private StrictLeaseMilestones() {}

    /** Starts a strict lease milestone in status created. */
    public static StrictLeaseMilestone newStrictLeaseMilestone(String code, String title) {
        return new StrictLeaseMilestone(code, title, 0, 0.0, "", 0.0, "", StrictLeaseMilestoneStatus.CREATED);
    }
}
