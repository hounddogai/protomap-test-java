package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientPolicyBreachForecastRules {
    private LenientPolicyBreachForecastRules() {}

    public static LenientPolicyBreachForecastValidator defaultLenientPolicyBreachForecastValidator() {
        return new LenientPolicyBreachForecastValidator(
                new ArrayList<>(List.of(
                        new LenientPolicyBreachForecastWindowDaysRangeRule(32, 3600),
                        new LenientPolicyBreachForecastCodePrefixRule("Q"),
                        new LenientPolicyBreachForecastCodeLengthRule(86400),
                        new LenientPolicyBreachForecastRequiredTitleRule("lenient policy breach forecast needs this field"))));
    }
}
