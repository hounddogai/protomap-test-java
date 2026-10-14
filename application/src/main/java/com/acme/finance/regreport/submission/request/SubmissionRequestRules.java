package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionRequestRules {
    private SubmissionRequestRules() {}

    public static SubmissionRequestValidator defaultSubmissionRequestValidator() {
        return new SubmissionRequestValidator(
                new ArrayList<>(List.of(
                        new SubmissionRequestRequiredPhoneRule("submission request needs an entry"),
                        new SubmissionRequestEndsAtRangeRule(16, 32),
                        new SubmissionRequestWindowDaysRangeRule(64, 3600),
                        new SubmissionRequestRequiredTitleRule("submission request needs this field"),
                        new SubmissionRequestRequiredCounterpartyRule("submission request needs this field"))));
    }
}
