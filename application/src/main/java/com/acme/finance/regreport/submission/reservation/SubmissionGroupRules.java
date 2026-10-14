package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionGroupRules {
    private SubmissionGroupRules() {}

    public static SubmissionGroupValidator defaultSubmissionGroupValidator() {
        return new SubmissionGroupValidator(
                new ArrayList<>(List.of(
                        new SubmissionGroupAllowedNotesRule(new ArrayList<>(List.of("capped", "seasonal"))),
                        new SubmissionGroupLabelLengthRule(1000),
                        new SubmissionGroupRequiredNotesRule("submission group needs a value"),
                        new SubmissionGroupCodePrefixRule("ACM"),
                        new SubmissionGroupCodeLengthRule(255))));
    }
}
