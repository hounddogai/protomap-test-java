package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionTemplateRules {
    private SubmissionTemplateRules() {}

    public static SubmissionTemplateValidator defaultSubmissionTemplateValidator() {
        return new SubmissionTemplateValidator(
                new ArrayList<>(List.of(
                        new SubmissionTemplateRequiredTitleRule("submission template needs an entry"),
                        new SubmissionTemplateCodePrefixRule("X"),
                        new SubmissionTemplateAllowedCodeRule(new ArrayList<>(List.of("pending", "lenient"))),
                        new SubmissionTemplateRequiredCodeRule("submission template needs an entry"),
                        new SubmissionTemplateTimezoneLengthRule(16))));
    }
}
