package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public final class StrictDriverPlanRules {
    private StrictDriverPlanRules() {}

    public static StrictDriverPlanValidator defaultStrictDriverPlanValidator() {
        return new StrictDriverPlanValidator(
                new ArrayList<>(List.of(
                        new StrictDriverPlanNameLengthRule(16),
                        new StrictDriverPlanRequiredCodeRule("strict driver plan needs a value"),
                        new StrictDriverPlanRegionLengthRule(16))));
    }
}
