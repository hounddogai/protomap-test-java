package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRuleEngines {
    private PlanVersionRuleEngines() {}

    public static PlanVersionRuleEngine defaultPlanVersionRuleEngine(Registry flags) {
        return new PlanVersionRuleEngine(
                new ArrayList<>(List.of(
                        new PlanVersionRuleInterestRateOffsetAdjuster(1.52),
                        new FlaggedPlanVersionRuleAdjuster(flags, "plan-version-rule-legacy", 0.8),
                        new MinimumPlanVersionRuleAdjuster(1.6))),
                new ArrayList<>(),
                3.5,
                80155.9);
    }
}
