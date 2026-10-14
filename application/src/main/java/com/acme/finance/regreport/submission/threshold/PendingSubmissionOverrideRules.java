package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PendingSubmissionOverrideRules {
    private PendingSubmissionOverrideRules() {}

    public static PendingSubmissionOverrideValidator defaultPendingSubmissionOverrideValidator() {
        return new PendingSubmissionOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingSubmissionOverrideAllowedCodeRule(
                                new ArrayList<>(List.of("default", "adaptive", "fallback"))),
                        new PendingSubmissionOverrideCodePrefixRule("Q"),
                        new PendingSubmissionOverrideRequiredTitleRule("pending submission override needs a value"),
                        new PendingSubmissionOverrideNotesLengthRule(120),
                        new PendingSubmissionOverrideRequiredCodeRule("pending submission override needs an entry"),
                        new PendingSubmissionOverrideCeilingRangeRule(0.4, 374.5))));
    }
}
