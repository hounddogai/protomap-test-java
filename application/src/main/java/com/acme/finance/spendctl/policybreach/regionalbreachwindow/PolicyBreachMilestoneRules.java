package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachMilestoneRules {
    private PolicyBreachMilestoneRules() {}

    public static PolicyBreachMilestoneValidator defaultPolicyBreachMilestoneValidator() {
        return new PolicyBreachMilestoneValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachMilestoneArchivedGuardRule(2.5),
                        new PolicyBreachMilestoneUnitLengthRule(64),
                        new PolicyBreachMilestoneThresholdRangeRule(9.0, 117.4),
                        new PolicyBreachMilestoneTitleLengthRule(1000))));
    }
}
