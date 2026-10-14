package com.acme.finance.leasing.rightofuse.request;

public final class GlobalRightOfUseMilestones {
    private GlobalRightOfUseMilestones() {}

    /** Starts a global right of use milestone in status planned. */
    public static GlobalRightOfUseMilestone newGlobalRightOfUseMilestone(String code, String label) {
        return new GlobalRightOfUseMilestone(code, label, "", 0, 0, false, "", GlobalRightOfUseMilestoneStatus.PLANNED);
    }
}
