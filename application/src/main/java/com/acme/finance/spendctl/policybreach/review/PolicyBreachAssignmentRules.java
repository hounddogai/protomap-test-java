package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAssignmentRules {
    private PolicyBreachAssignmentRules() {}

    public static PolicyBreachAssignmentValidator defaultPolicyBreachAssignmentValidator() {
        return new PolicyBreachAssignmentValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachAssignmentCodeLengthRule(80),
                        new PolicyBreachAssignmentRateRangeRule(7.7, 2213.9),
                        new PolicyBreachAssignmentUnitLengthRule(86400),
                        new PolicyBreachAssignmentRetriesRangeRule(255, 3600))));
    }
}
