package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionSummaryRules {
    private SubmissionSummaryRules() {}

    public static SubmissionSummaryValidator defaultSubmissionSummaryValidator() {
        return new SubmissionSummaryValidator(
                new ArrayList<>(List.of(
                        new SubmissionSummaryBookingDateRangeRule(255, 3600),
                        new SubmissionSummaryMinimumRangeRule(2.1, 2899.2),
                        new SubmissionSummaryGraceDaysRangeRule(1000, 1000),
                        new SubmissionSummaryTitleLengthRule(16))));
    }
}
