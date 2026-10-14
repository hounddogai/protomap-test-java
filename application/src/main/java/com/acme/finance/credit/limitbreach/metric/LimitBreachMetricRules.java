package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachMetricRules {
    private LimitBreachMetricRules() {}

    public static LimitBreachMetricValidator defaultLimitBreachMetricValidator() {
        return new LimitBreachMetricValidator(
                new ArrayList<>(List.of(
                        new LimitBreachMetricCodePrefixRule("Q"),
                        new LimitBreachMetricStartsAtRangeRule(80, 120),
                        new LimitBreachMetricAllowedCodeRule(new ArrayList<>(List.of("pending", "pending", "batched"))))));
    }
}
