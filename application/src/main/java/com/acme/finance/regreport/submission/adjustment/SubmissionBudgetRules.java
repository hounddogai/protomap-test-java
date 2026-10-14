package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionBudgetRules {
    private SubmissionBudgetRules() {}

    public static SubmissionBudgetValidator defaultSubmissionBudgetValidator() {
        return new SubmissionBudgetValidator(
                new ArrayList<>(List.of(
                        new SubmissionBudgetRevisionRangeRule(80, 255),
                        new SubmissionBudgetRequiredCodeRule("submission budget needs a value"),
                        new SubmissionBudgetRequiredTitleRule("submission budget needs this field"),
                        new SubmissionBudgetMarginRangeRule(5.6, 2369.6),
                        new SubmissionBudgetStartsAtRangeRule(255, 3600),
                        new SubmissionBudgetTitleLengthRule(64))));
    }
}
