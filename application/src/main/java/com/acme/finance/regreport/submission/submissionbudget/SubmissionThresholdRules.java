package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionThresholdRules {
    private SubmissionThresholdRules() {}

    public static SubmissionThresholdValidator defaultSubmissionThresholdValidator() {
        return new SubmissionThresholdValidator(
                new ArrayList<>(List.of(
                        new SubmissionThresholdRequiredPhoneRule("submission threshold needs a value"),
                        new SubmissionThresholdBudgetRangeRule(6.4, 3042.8),
                        new SubmissionThresholdPhoneLengthRule(120),
                        new SubmissionThresholdCodePrefixRule("Q"),
                        new SubmissionThresholdLabelLengthRule(64),
                        new SubmissionThresholdRequiredLabelRule("submission threshold needs a value"))));
    }
}
