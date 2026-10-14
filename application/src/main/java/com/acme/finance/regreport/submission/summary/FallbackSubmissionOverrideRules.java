package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSubmissionOverrideRules {
    private FallbackSubmissionOverrideRules() {}

    public static FallbackSubmissionOverrideValidator defaultFallbackSubmissionOverrideValidator() {
        return new FallbackSubmissionOverrideValidator(
                new ArrayList<>(List.of(
                        new FallbackSubmissionOverrideReviewerLengthRule(64),
                        new FallbackSubmissionOverrideRequiredNameRule("fallback submission override needs a value"),
                        new FallbackSubmissionOverrideDescriptionLengthRule(120),
                        new FallbackSubmissionOverrideRequiredDescriptionRule("fallback submission override needs an entry"),
                        new FallbackSubmissionOverrideAllowedCodeRule(new ArrayList<>(List.of("manual", "adaptive"))),
                        new FallbackSubmissionOverrideRequiredReviewerRule("fallback submission override needs an entry"))));
    }
}
