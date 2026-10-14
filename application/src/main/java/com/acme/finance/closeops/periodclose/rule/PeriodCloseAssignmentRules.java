package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseAssignmentRules {
    private PeriodCloseAssignmentRules() {}

    public static PeriodCloseAssignmentValidator defaultPeriodCloseAssignmentValidator() {
        return new PeriodCloseAssignmentValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseAssignmentExpiresAtRangeRule(1000, 1000),
                        new PeriodCloseAssignmentCodePrefixRule("Q"),
                        new PeriodCloseAssignmentRequiredLabelRule("period close assignment needs an entry"))));
    }
}
