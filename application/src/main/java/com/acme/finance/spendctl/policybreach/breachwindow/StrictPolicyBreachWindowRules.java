package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public final class StrictPolicyBreachWindowRules {
    private StrictPolicyBreachWindowRules() {}

    public static StrictPolicyBreachWindowValidator defaultStrictPolicyBreachWindowValidator() {
        return new StrictPolicyBreachWindowValidator(
                new ArrayList<>(List.of(
                        new StrictPolicyBreachWindowRateRangeRule(6.0, 4174.5),
                        new StrictPolicyBreachWindowRevisionRangeRule(64, 80),
                        new StrictPolicyBreachWindowNameLengthRule(16),
                        new StrictPolicyBreachWindowCodePrefixRule("Q"),
                        new StrictPolicyBreachWindowCountryLengthRule(3600),
                        new StrictPolicyBreachWindowCodeLengthRule(32))));
    }
}
