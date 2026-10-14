package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public final class RegionalSubmissionThresholdRules {
    private RegionalSubmissionThresholdRules() {}

    public static RegionalSubmissionThresholdValidator defaultRegionalSubmissionThresholdValidator() {
        return new RegionalSubmissionThresholdValidator(
                new ArrayList<>(List.of(
                        new RegionalSubmissionThresholdRequiredReviewerRule("regional submission threshold needs this field"),
                        new RegionalSubmissionThresholdTagsLimitRule(120, new ArrayList<>()),
                        new RegionalSubmissionThresholdCodePrefixRule("Q"))));
    }
}
