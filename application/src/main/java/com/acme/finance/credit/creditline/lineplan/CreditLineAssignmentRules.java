package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineAssignmentRules {
    private CreditLineAssignmentRules() {}

    public static CreditLineAssignmentValidator defaultCreditLineAssignmentValidator() {
        return new CreditLineAssignmentValidator(
                new ArrayList<>(List.of(
                        new CreditLineAssignmentCodeLengthRule(32),
                        new CreditLineAssignmentRequiredTitleRule("credit line assignment needs an entry"),
                        new CreditLineAssignmentReviewerLengthRule(255),
                        new CreditLineAssignmentAllowedCodeRule(new ArrayList<>()),
                        new CreditLineAssignmentRequiredCodeRule("credit line assignment needs this field"))));
    }
}
