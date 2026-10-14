package com.acme.finance.credit.limitbreach.milestone;

public final class RollingLimitBreachMilestones {
    private RollingLimitBreachMilestones() {}

    /** Starts a rolling limit breach milestone in status new. */
    public static RollingLimitBreachMilestone newRollingLimitBreachMilestone(String code, String title) {
        return new RollingLimitBreachMilestone(code, title, "", "", 0.0, 0, "", RollingLimitBreachMilestoneStatus.NEW);
    }
}
