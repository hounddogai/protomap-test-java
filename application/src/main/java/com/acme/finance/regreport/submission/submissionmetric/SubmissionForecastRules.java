package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionForecastRules {
    private SubmissionForecastRules() {}

    public static SubmissionForecastValidator defaultSubmissionForecastValidator() {
        return new SubmissionForecastValidator(
                new ArrayList<>(List.of(
                        new SubmissionForecastRequiredLocaleRule("submission forecast needs this field"),
                        new SubmissionForecastRequiredCodeRule("submission forecast needs this field"),
                        new SubmissionForecastCodeLengthRule(1000))));
    }
}
