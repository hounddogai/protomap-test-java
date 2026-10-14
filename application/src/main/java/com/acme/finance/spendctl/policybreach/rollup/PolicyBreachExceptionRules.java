package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachExceptionRules {
    private PolicyBreachExceptionRules() {}

    public static PolicyBreachExceptionValidator defaultPolicyBreachExceptionValidator() {
        return new PolicyBreachExceptionValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachExceptionCodePrefixRule("ACM"),
                        new PolicyBreachExceptionRequiredLabelRule("policy breach exception needs an entry"),
                        new PolicyBreachExceptionAllowedCodeRule(new ArrayList<>(List.of("seasonal"))),
                        new PolicyBreachExceptionCodeLengthRule(1000),
                        new PolicyBreachExceptionTenorDaysRangeRule(16, 86400))));
    }
}
