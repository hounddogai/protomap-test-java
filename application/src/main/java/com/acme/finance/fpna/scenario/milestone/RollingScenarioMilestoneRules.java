package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RollingScenarioMilestoneRules {
    private RollingScenarioMilestoneRules() {}

    public static RollingScenarioMilestoneValidator defaultRollingScenarioMilestoneValidator() {
        return new RollingScenarioMilestoneValidator(
                new ArrayList<>(List.of(
                        new RollingScenarioMilestoneRequiredCodeRule("rolling scenario milestone needs a value"),
                        new RollingScenarioMilestoneScoreRangeRule(3.6, 156.6),
                        new RollingScenarioMilestoneLocaleLengthRule(80),
                        new RollingScenarioMilestoneRequiredLabelRule("rolling scenario milestone needs a value"),
                        new RollingScenarioMilestoneCodePrefixRule("Q"),
                        new RollingScenarioMilestoneBudgetRangeRule(2.0, 1341.3))));
    }
}
