package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class RollingPolicyBreachMetricRules {
    private RollingPolicyBreachMetricRules() {}

    public static RollingPolicyBreachMetricValidator defaultRollingPolicyBreachMetricValidator() {
        return new RollingPolicyBreachMetricValidator(
                new ArrayList<>(List.of(
                        new RollingPolicyBreachMetricCodePrefixRule("Q"),
                        new RollingPolicyBreachMetricAllowedGlAccountRule(new ArrayList<>(List.of("primary", "rolling"))),
                        new RollingPolicyBreachMetricRequiredGlAccountRule("rolling policy breach metric needs an entry"),
                        new RollingPolicyBreachMetricTitleLengthRule(3600),
                        new RollingPolicyBreachMetricCodeLengthRule(32),
                        new RollingPolicyBreachMetricRequiredTitleRule("rolling policy breach metric needs a value"))));
    }
}
