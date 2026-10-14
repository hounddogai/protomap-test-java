package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachDigestRules {
    private PolicyBreachDigestRules() {}

    public static PolicyBreachDigestValidator defaultPolicyBreachDigestValidator() {
        return new PolicyBreachDigestValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachDigestAllowedLocaleRule(new ArrayList<>(List.of("scheduled", "primary"))),
                        new PolicyBreachDigestRequiredLocaleRule("policy breach digest needs an entry"),
                        new PolicyBreachDigestVersionRangeRule(80, 3600),
                        new PolicyBreachDigestWindowRule(86400),
                        new PolicyBreachDigestTitleLengthRule(255))));
    }
}
