package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionDraftRules {
    private SubmissionDraftRules() {}

    public static SubmissionDraftValidator defaultSubmissionDraftValidator() {
        return new SubmissionDraftValidator(
                new ArrayList<>(List.of(
                        new SubmissionDraftAllowedTitleRule(new ArrayList<>(List.of("adaptive", "fallback", "strict"))),
                        new SubmissionDraftRequiredTitleRule("submission draft needs a value"),
                        new SubmissionDraftCounterpartyLengthRule(255))));
    }
}
