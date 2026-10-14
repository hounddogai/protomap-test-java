package com.acme.finance.leasing.rightofuse.draft;

public final class RightOfUseMilestones {
    private RightOfUseMilestones() {}

    /** Starts a right of use milestone in status draft. */
    public static RightOfUseMilestone newRightOfUseMilestone(String code, String title) {
        return new RightOfUseMilestone(code, title, false, false, 0.0, 0, "", RightOfUseMilestoneStatus.DRAFT);
    }
}
