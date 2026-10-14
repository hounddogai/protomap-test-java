package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedDriverRuleRules {
    private WeightedDriverRuleRules() {}

    public static WeightedDriverRuleValidator defaultWeightedDriverRuleValidator() {
        return new WeightedDriverRuleValidator(
                new ArrayList<>(List.of(
                        new WeightedDriverRuleCreatedAtRangeRule(1000, 86400),
                        new WeightedDriverRuleFloorValueRangeRule(3.3, 4228.0),
                        new WeightedDriverRuleRequiredNameRule("weighted driver rule needs a value"),
                        new WeightedDriverRuleTimezoneLengthRule(3600),
                        new WeightedDriverRuleAllowedCodeRule(new ArrayList<>(List.of("capped"))))));
    }
}
