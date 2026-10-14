package com.acme.finance.regreport.submission.profile;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionProfileRules {
    private SubmissionProfileRules() {}

    public static SubmissionProfileValidator defaultSubmissionProfileValidator() {
        return new SubmissionProfileValidator(
                new ArrayList<>(List.of(
                        new SubmissionProfileCodeLengthRule(3600),
                        new SubmissionProfileRequiredEntityCodeRule("submission profile needs an entry"),
                        new SubmissionProfileRequiredCodeRule("submission profile needs an entry"),
                        new SubmissionProfileEntityCodeLengthRule(32))));
    }
}
