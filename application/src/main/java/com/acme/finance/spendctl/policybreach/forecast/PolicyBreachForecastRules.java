package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachForecastRules {
    private PolicyBreachForecastRules() {}

    public static PolicyBreachForecastValidator defaultPolicyBreachForecastValidator() {
        return new PolicyBreachForecastValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachForecastCodeLengthRule(3600),
                        new PolicyBreachForecastCodePrefixRule("ACM"),
                        new PolicyBreachForecastRequiredOwnerIdRule("policy breach forecast needs an entry"),
                        new PolicyBreachForecastDiscountRangeRule(1.6, 2258.5))));
    }
}
