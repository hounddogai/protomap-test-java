package com.acme.finance.regreport.submission.digest;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionDigestRules {
    private SubmissionDigestRules() {}

    public static SubmissionDigestValidator defaultSubmissionDigestValidator() {
        return new SubmissionDigestValidator(
                new ArrayList<>(List.of(
                        new SubmissionDigestBookingDateRangeRule(32, 32),
                        new SubmissionDigestTitleLengthRule(255),
                        new SubmissionDigestAttemptsRangeRule(120, 1000),
                        new SubmissionDigestRequiredTitleRule("submission digest needs an entry"))));
    }
}
