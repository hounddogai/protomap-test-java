package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachSummaryRules {
    private PolicyBreachSummaryRules() {}

    public static PolicyBreachSummaryValidator defaultPolicyBreachSummaryValidator() {
        return new PolicyBreachSummaryValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachSummaryCodeLengthRule(64),
                        new PolicyBreachSummaryRequiredTitleRule("policy breach summary needs this field"),
                        new PolicyBreachSummaryDurationMinutesRangeRule(3600, 86400),
                        new PolicyBreachSummaryAllowedCodeRule(new ArrayList<>(List.of("weighted"))))));
    }
}
