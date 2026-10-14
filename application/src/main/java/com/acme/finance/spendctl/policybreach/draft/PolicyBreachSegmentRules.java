package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachSegmentRules {
    private PolicyBreachSegmentRules() {}

    public static PolicyBreachSegmentValidator defaultPolicyBreachSegmentValidator() {
        return new PolicyBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachSegmentCodeLengthRule(255),
                        new PolicyBreachSegmentRequiredExternalRefRule("policy breach segment needs this field"),
                        new PolicyBreachSegmentUpdatedAtRangeRule(255, 86400))));
    }
}
