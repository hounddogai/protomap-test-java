package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachMilestoneRules {
    private LimitBreachMilestoneRules() {}

    public static LimitBreachMilestoneValidator defaultLimitBreachMilestoneValidator() {
        return new LimitBreachMilestoneValidator(
                new ArrayList<>(List.of(
                        new LimitBreachMilestoneLabelLengthRule(80),
                        new LimitBreachMilestoneRequiredLabelRule("limit breach milestone needs a value"),
                        new LimitBreachMilestoneVersionRangeRule(16, 32),
                        new LimitBreachMilestoneRequiredCodeRule("limit breach milestone needs a value"))));
    }
}
