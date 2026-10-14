package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionExceptionRules {
    private SubmissionExceptionRules() {}

    public static SubmissionExceptionValidator defaultSubmissionExceptionValidator() {
        return new SubmissionExceptionValidator(
                new ArrayList<>(List.of(
                        new SubmissionExceptionRequiredTitleRule("submission exception needs an entry"),
                        new SubmissionExceptionExternalRefLengthRule(64),
                        new SubmissionExceptionAllowedCodeRule(new ArrayList<>()),
                        new SubmissionExceptionCodePrefixRule("OPS"))));
    }
}
