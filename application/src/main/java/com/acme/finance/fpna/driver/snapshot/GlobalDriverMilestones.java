package com.acme.finance.fpna.driver.snapshot;

public final class GlobalDriverMilestones {
    private GlobalDriverMilestones() {}

    /** Starts a global driver milestone in status open. */
    public static GlobalDriverMilestone newGlobalDriverMilestone(String code, String label) {
        return new GlobalDriverMilestone(code, label, 0, "", 0, 0, 0, "", "", 0, GlobalDriverMilestoneStatus.OPEN);
    }
}
