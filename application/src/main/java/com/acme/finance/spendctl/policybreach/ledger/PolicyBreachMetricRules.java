package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachMetricRules {
    private PolicyBreachMetricRules() {}

    public static PolicyBreachMetricValidator defaultPolicyBreachMetricValidator() {
        return new PolicyBreachMetricValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachMetricCodePrefixRule("OPS"),
                        new PolicyBreachMetricCodeLengthRule(32),
                        new PolicyBreachMetricRequiredTitleRule("policy breach metric needs an entry"),
                        new PolicyBreachMetricRatioRangeRule(9.3, 358.7))));
    }
}
