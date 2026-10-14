package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPolicyBreachMetricRules {
    private WeightedPolicyBreachMetricRules() {}

    public static WeightedPolicyBreachMetricValidator defaultWeightedPolicyBreachMetricValidator() {
        return new WeightedPolicyBreachMetricValidator(
                new ArrayList<>(List.of(
                        new WeightedPolicyBreachMetricRateRangeRule(9.9, 1408.7),
                        new WeightedPolicyBreachMetricCodePrefixRule("REF"),
                        new WeightedPolicyBreachMetricSegmentLengthRule(120),
                        new WeightedPolicyBreachMetricActiveGuardRule(2.2),
                        new WeightedPolicyBreachMetricTitleLengthRule(1000),
                        new WeightedPolicyBreachMetricAllowedInvoiceRefRule(new ArrayList<>(List.of("capped", "scheduled"))))));
    }
}
