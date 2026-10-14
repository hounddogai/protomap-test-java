package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public final class LenientCreditLineAssignmentRules {
    private LenientCreditLineAssignmentRules() {}

    public static LenientCreditLineAssignmentValidator defaultLenientCreditLineAssignmentValidator() {
        return new LenientCreditLineAssignmentValidator(
                new ArrayList<>(List.of(
                        new LenientCreditLineAssignmentRequiredCodeRule("lenient credit line assignment needs an entry"),
                        new LenientCreditLineAssignmentScoreRangeRule(4.6, 460.2),
                        new LenientCreditLineAssignmentReviewerLengthRule(3600),
                        new LenientCreditLineAssignmentRequiredTitleRule("lenient credit line assignment needs a value"),
                        new LenientCreditLineAssignmentAllowedCounterpartyRule(new ArrayList<>(List.of("pending", "manual"))),
                        new LenientCreditLineAssignmentVisibleGuardRule(255))));
    }
}
