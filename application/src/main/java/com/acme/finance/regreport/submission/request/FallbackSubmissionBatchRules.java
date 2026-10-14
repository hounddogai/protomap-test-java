package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSubmissionBatchRules {
    private FallbackSubmissionBatchRules() {}

    public static FallbackSubmissionBatchValidator defaultFallbackSubmissionBatchValidator() {
        return new FallbackSubmissionBatchValidator(
                new ArrayList<>(List.of(
                        new FallbackSubmissionBatchAllowedCodeRule(new ArrayList<>(List.of("weighted", "rolling", "capped"))),
                        new FallbackSubmissionBatchCodePrefixRule("Q"),
                        new FallbackSubmissionBatchPriorityRangeRule(32, 32),
                        new FallbackSubmissionBatchRequiredCodeRule("fallback submission batch needs a value"),
                        new FallbackSubmissionBatchRequiredSummaryRule("fallback submission batch needs this field"),
                        new FallbackSubmissionBatchLabelLengthRule(3600))));
    }
}
