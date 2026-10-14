package com.acme.finance.credit.limitbreach.group;

public final class LimitBreachMilestones {
    private LimitBreachMilestones() {}

    /** Starts a limit breach milestone in status requested. */
    public static LimitBreachMilestone newLimitBreachMilestone(String code, String label) {
        return new LimitBreachMilestone(code, label, "", 0.0, 0.0, 0, "", 0, "", LimitBreachMilestoneStatus.REQUESTED);
    }
}
