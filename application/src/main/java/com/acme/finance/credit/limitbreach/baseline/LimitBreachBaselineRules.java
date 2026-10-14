package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachBaselineRules {
    private LimitBreachBaselineRules() {}

    public static LimitBreachBaselineValidator defaultLimitBreachBaselineValidator() {
        return new LimitBreachBaselineValidator(
                new ArrayList<>(List.of(
                        new LimitBreachBaselineAllowedReviewerRule(new ArrayList<>(List.of("lenient", "adaptive", "lenient"))),
                        new LimitBreachBaselineVersionRangeRule(64, 86400),
                        new LimitBreachBaselineGraceDaysRangeRule(64, 86400),
                        new LimitBreachBaselineRequiredNameRule("limit breach baseline needs an entry"))));
    }
}
