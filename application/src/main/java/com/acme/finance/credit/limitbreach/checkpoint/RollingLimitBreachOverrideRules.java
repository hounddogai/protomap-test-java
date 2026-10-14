package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class RollingLimitBreachOverrideRules {
    private RollingLimitBreachOverrideRules() {}

    public static RollingLimitBreachOverrideValidator defaultRollingLimitBreachOverrideValidator() {
        return new RollingLimitBreachOverrideValidator(
                new ArrayList<>(List.of(
                        new RollingLimitBreachOverrideInterestRateRangeRule(3.2, 2492.3),
                        new RollingLimitBreachOverrideCodeLengthRule(1000),
                        new RollingLimitBreachOverrideRequiredCodeRule("rolling limit breach override needs a value"))));
    }
}
