package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSubmissionDraftRules {
    private AdaptiveSubmissionDraftRules() {}

    public static AdaptiveSubmissionDraftValidator defaultAdaptiveSubmissionDraftValidator() {
        return new AdaptiveSubmissionDraftValidator(
                new ArrayList<>(List.of(
                        new AdaptiveSubmissionDraftCodeLengthRule(86400),
                        new AdaptiveSubmissionDraftNameLengthRule(255),
                        new AdaptiveSubmissionDraftScoreRangeRule(5.0, 1596.7),
                        new AdaptiveSubmissionDraftAllowedNameRule(new ArrayList<>(List.of("lenient", "batched", "regional"))),
                        new AdaptiveSubmissionDraftAmountRangeRule(0.0, 2263.0))));
    }
}
