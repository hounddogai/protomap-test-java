package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;

public final class PolicyBreachMilestones {
    private PolicyBreachMilestones() {}

    /** Starts a policy breach milestone in status new. */
    public static PolicyBreachMilestone newPolicyBreachMilestone(String code, String title) {
        return new PolicyBreachMilestone(
                code,
                title,
                "",
                0.0,
                0.0,
                false,
                false,
                new ArrayList<>(),
                PolicyBreachMilestoneStatus.NEW);
    }
}
