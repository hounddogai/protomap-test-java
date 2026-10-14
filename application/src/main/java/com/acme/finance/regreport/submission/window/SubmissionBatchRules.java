package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionBatchRules {
    private SubmissionBatchRules() {}

    public static SubmissionBatchValidator defaultSubmissionBatchValidator() {
        return new SubmissionBatchValidator(
                new ArrayList<>(List.of(
                        new SubmissionBatchBatchSizeRangeRule(80, 1000),
                        new SubmissionBatchCodePrefixRule("X"),
                        new SubmissionBatchFiscalPeriodLengthRule(80),
                        new SubmissionBatchRequiredFiscalPeriodRule("submission batch needs an entry"),
                        new SubmissionBatchRequiredTitleRule("submission batch needs an entry"),
                        new SubmissionBatchScoreRangeRule(1.9, 2001.9))));
    }
}
