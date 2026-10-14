package com.acme.finance.leasing.renewal.policy;

public final class RollingRenewalMilestones {
    private RollingRenewalMilestones() {}

    /** Starts a rolling renewal milestone in status new. */
    public static RollingRenewalMilestone newRollingRenewalMilestone(String code, String name) {
        return new RollingRenewalMilestone(code, name, "", 0, 0, RollingRenewalMilestoneStatus.NEW);
    }
}
