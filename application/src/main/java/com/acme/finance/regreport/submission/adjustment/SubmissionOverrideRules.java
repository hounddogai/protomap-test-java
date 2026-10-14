package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionOverrideRules {
    private SubmissionOverrideRules() {}

    public static SubmissionOverrideValidator defaultSubmissionOverrideValidator() {
        return new SubmissionOverrideValidator(
                new ArrayList<>(List.of(
                        new SubmissionOverrideLabelLengthRule(120),
                        new SubmissionOverrideCodeLengthRule(80),
                        new SubmissionOverrideRetriesRangeRule(32, 1000),
                        new SubmissionOverrideEntityCodeLengthRule(64))));
    }
}
