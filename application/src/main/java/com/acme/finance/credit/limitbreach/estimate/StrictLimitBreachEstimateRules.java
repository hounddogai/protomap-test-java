package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StrictLimitBreachEstimateRules {
    private StrictLimitBreachEstimateRules() {}

    public static StrictLimitBreachEstimateValidator defaultStrictLimitBreachEstimateValidator() {
        return new StrictLimitBreachEstimateValidator(
                new ArrayList<>(List.of(
                        new StrictLimitBreachEstimateGraceDaysRangeRule(80, 3600),
                        new StrictLimitBreachEstimateRequiredOwnerIdRule("strict limit breach estimate needs this field"),
                        new StrictLimitBreachEstimateTitleLengthRule(32),
                        new StrictLimitBreachEstimateUpdatedAtRangeRule(255, 86400),
                        new StrictLimitBreachEstimateRequiredTitleRule("strict limit breach estimate needs this field"),
                        new StrictLimitBreachEstimateAllowedExternalRefRule(new ArrayList<>(List.of("manual", "manual"))))));
    }
}
