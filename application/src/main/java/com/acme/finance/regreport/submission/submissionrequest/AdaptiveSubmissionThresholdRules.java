package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSubmissionThresholdRules {
    private AdaptiveSubmissionThresholdRules() {}

    public static AdaptiveSubmissionThresholdValidator defaultAdaptiveSubmissionThresholdValidator() {
        return new AdaptiveSubmissionThresholdValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSubmissionThresholdRetriesRangeRule(80, 1000),
                        new AdaptiveSubmissionThresholdAllowedSummaryRule(new ArrayList<>(List.of("manual", "fallback"))),
                        new AdaptiveSubmissionThresholdUpdatedAtRangeRule(16, 120))));
    }
}
