package com.acme.finance.leasing.rightofuse.digest;

public final class RollingRightOfUseMilestones {
    private RollingRightOfUseMilestones() {}

    /** Starts a rolling right of use milestone in status requested. */
    public static RollingRightOfUseMilestone newRollingRightOfUseMilestone(String code, String label) {
        return new RollingRightOfUseMilestone(
                code,
                label,
                0.0,
                0.0,
                "",
                "",
                RollingRightOfUseMilestoneStatus.REQUESTED);
    }
}
