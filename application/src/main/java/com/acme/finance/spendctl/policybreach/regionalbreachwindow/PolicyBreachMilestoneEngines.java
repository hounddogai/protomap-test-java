package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachMilestoneEngines {
    private PolicyBreachMilestoneEngines() {}

    public static PolicyBreachMilestoneEngine defaultPolicyBreachMilestoneEngine(Registry flags) {
        return new PolicyBreachMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumPolicyBreachMilestoneAdjuster(0.6),
                        new CapPolicyBreachMilestoneAdjuster(31163.0),
                        new FlaggedPolicyBreachMilestoneAdjuster(flags, "policy-breach-milestone-regional", 1.3),
                        new TieredPolicyBreachMilestoneAdjuster(
                                new ArrayList<>(List.of(1838.0, 5735.0)),
                                new ArrayList<>(List.of(0.96, 1.09))),
                        new PolicyBreachMilestoneRateOffsetAdjuster(0.05),
                        new PercentPolicyBreachMilestoneAdjuster(-24.6))),
                new ArrayList<>(),
                2.2,
                62357.2);
    }
}
