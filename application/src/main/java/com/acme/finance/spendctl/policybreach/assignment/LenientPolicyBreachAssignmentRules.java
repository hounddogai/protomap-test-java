package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LenientPolicyBreachAssignmentRules {
    private LenientPolicyBreachAssignmentRules() {}

    public static LenientPolicyBreachAssignmentValidator defaultLenientPolicyBreachAssignmentValidator() {
        return new LenientPolicyBreachAssignmentValidator(
                new ArrayList<>(List.of(
                        new LenientPolicyBreachAssignmentLimitRangeRule(1000, 1000),
                        new LenientPolicyBreachAssignmentCodeLengthRule(255),
                        new LenientPolicyBreachAssignmentRequiredChecksumRule("lenient policy breach assignment needs an entry"),
                        new LenientPolicyBreachAssignmentRequiredCodeRule("lenient policy breach assignment needs a value"))));
    }
}
