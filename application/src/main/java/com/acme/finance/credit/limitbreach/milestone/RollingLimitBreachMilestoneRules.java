package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RollingLimitBreachMilestoneRules {
    private RollingLimitBreachMilestoneRules() {}

    public static RollingLimitBreachMilestoneValidator defaultRollingLimitBreachMilestoneValidator() {
        return new RollingLimitBreachMilestoneValidator(
                new ArrayList<>(List.of(
                        new RollingLimitBreachMilestoneTitleLengthRule(16),
                        new RollingLimitBreachMilestoneSummaryLengthRule(32),
                        new RollingLimitBreachMilestoneBatchSizeRangeRule(32, 3600),
                        new RollingLimitBreachMilestoneAllowedExternalRefRule(new ArrayList<>(List.of("weighted", "lenient"))))));
    }
}
