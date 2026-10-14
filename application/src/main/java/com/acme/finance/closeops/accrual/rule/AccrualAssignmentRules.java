package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public final class AccrualAssignmentRules {
    private AccrualAssignmentRules() {}

    public static AccrualAssignmentValidator defaultAccrualAssignmentValidator() {
        return new AccrualAssignmentValidator(
                new ArrayList<>(List.of(
                        new AccrualAssignmentCodePrefixRule("X"),
                        new AccrualAssignmentAllowedReviewerRule(new ArrayList<>(List.of("tiered", "primary"))),
                        new AccrualAssignmentRequiredReviewerRule("accrual assignment needs this field"),
                        new AccrualAssignmentRequiredNameRule("accrual assignment needs an entry"),
                        new AccrualAssignmentValueDateRangeRule(1000, 3600))));
    }
}
