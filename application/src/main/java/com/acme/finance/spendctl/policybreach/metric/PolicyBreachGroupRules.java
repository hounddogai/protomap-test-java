package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachGroupRules {
    private PolicyBreachGroupRules() {}

    public static PolicyBreachGroupValidator defaultPolicyBreachGroupValidator() {
        return new PolicyBreachGroupValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachGroupExposureRangeRule(5.7, 1216.3),
                        new PolicyBreachGroupRequiredSourceRule("policy breach group needs an entry"),
                        new PolicyBreachGroupRequiredTitleRule("policy breach group needs an entry"),
                        new PolicyBreachGroupInterestRateRangeRule(2.3, 2611.2))));
    }
}
