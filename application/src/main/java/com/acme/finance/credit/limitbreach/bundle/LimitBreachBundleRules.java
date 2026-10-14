package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachBundleRules {
    private LimitBreachBundleRules() {}

    public static LimitBreachBundleValidator defaultLimitBreachBundleValidator() {
        return new LimitBreachBundleValidator(
                new ArrayList<>(List.of(
                        new LimitBreachBundleRequiredCodeRule("limit breach bundle needs this field"),
                        new LimitBreachBundleRequiredLabelRule("limit breach bundle needs an entry"),
                        new LimitBreachBundleThresholdRangeRule(9.1, 1524.8),
                        new LimitBreachBundleLabelLengthRule(3600))));
    }
}
