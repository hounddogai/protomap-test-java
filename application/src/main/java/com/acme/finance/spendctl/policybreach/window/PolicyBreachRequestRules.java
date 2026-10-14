package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachRequestRules {
    private PolicyBreachRequestRules() {}

    public static PolicyBreachRequestValidator defaultPolicyBreachRequestValidator() {
        return new PolicyBreachRequestValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachRequestCostRangeRule(1.6, 3090.3),
                        new PolicyBreachRequestTitleLengthRule(16),
                        new PolicyBreachRequestAmountRangeRule(9.4, 3364.9),
                        new PolicyBreachRequestGlAccountLengthRule(80),
                        new PolicyBreachRequestRateRangeRule(8.0, 1449.1),
                        new PolicyBreachRequestRequiredGlAccountRule("policy breach request needs a value"))));
    }
}
