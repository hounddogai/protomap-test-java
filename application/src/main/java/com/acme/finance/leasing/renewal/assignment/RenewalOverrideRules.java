package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RenewalOverrideRules {
    private RenewalOverrideRules() {}

    public static RenewalOverrideValidator defaultRenewalOverrideValidator() {
        return new RenewalOverrideValidator(
                new ArrayList<>(List.of(
                        new RenewalOverrideEndsAtRangeRule(80, 1000),
                        new RenewalOverrideRequiredTitleRule("renewal override needs a value"),
                        new RenewalOverrideBudgetRangeRule(1.1, 4963.2),
                        new RenewalOverrideCodePrefixRule("REF"))));
    }
}
