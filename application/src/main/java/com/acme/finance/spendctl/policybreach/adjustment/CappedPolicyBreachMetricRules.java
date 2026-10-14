package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class CappedPolicyBreachMetricRules {
    private CappedPolicyBreachMetricRules() {}

    public static CappedPolicyBreachMetricValidator defaultCappedPolicyBreachMetricValidator() {
        return new CappedPolicyBreachMetricValidator(
                new ArrayList<>(List.of(
                        new CappedPolicyBreachMetricCapacityRangeRule(1000, 86400),
                        new CappedPolicyBreachMetricTenorDaysRangeRule(16, 64),
                        new CappedPolicyBreachMetricRequiredSegmentRule("capped policy breach metric needs a value"))));
    }
}
