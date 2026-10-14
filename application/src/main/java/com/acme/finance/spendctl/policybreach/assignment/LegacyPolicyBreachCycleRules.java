package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachCycleRules {
    private LegacyPolicyBreachCycleRules() {}

    public static LegacyPolicyBreachCycleValidator defaultLegacyPolicyBreachCycleValidator() {
        return new LegacyPolicyBreachCycleValidator(
                new ArrayList<>(List.of(
                        new LegacyPolicyBreachCycleCodePrefixRule("Q"),
                        new LegacyPolicyBreachCycleRequiredReviewerRule("legacy policy breach cycle needs an entry"),
                        new LegacyPolicyBreachCycleTenorDaysRangeRule(16, 64),
                        new LegacyPolicyBreachCycleRequiredCodeRule("legacy policy breach cycle needs this field"),
                        new LegacyPolicyBreachCycleRequiredPhoneRule("legacy policy breach cycle needs a value"),
                        new LegacyPolicyBreachCycleReviewerLengthRule(64))));
    }
}
