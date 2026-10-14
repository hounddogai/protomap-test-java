package com.acme.finance.regreport.submission.submissionrequest;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionPreferenceRules {
    private SubmissionPreferenceRules() {}

    public static SubmissionPreferenceValidator defaultSubmissionPreferenceValidator() {
        return new SubmissionPreferenceValidator(
                new ArrayList<>(List.of(
                        new SubmissionPreferenceFiscalPeriodLengthRule(255),
                        new SubmissionPreferenceCodeLengthRule(64),
                        new SubmissionPreferenceTimezoneLengthRule(255))));
    }
}
