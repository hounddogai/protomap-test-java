package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public final class StrictSubmissionExceptionRules {
    private StrictSubmissionExceptionRules() {}

    public static StrictSubmissionExceptionValidator defaultStrictSubmissionExceptionValidator() {
        return new StrictSubmissionExceptionValidator(
                new ArrayList<>(List.of(
                        new StrictSubmissionExceptionRequiredLabelRule("strict submission exception needs this field"),
                        new StrictSubmissionExceptionRequiredGlAccountRule("strict submission exception needs a value"),
                        new StrictSubmissionExceptionRequiredCodeRule("strict submission exception needs a value"),
                        new StrictSubmissionExceptionBudgetRangeRule(7.9, 1361.5),
                        new StrictSubmissionExceptionLabelLengthRule(80),
                        new StrictSubmissionExceptionGlAccountLengthRule(3600))));
    }
}
