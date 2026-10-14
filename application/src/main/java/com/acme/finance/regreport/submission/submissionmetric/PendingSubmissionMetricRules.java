package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public final class PendingSubmissionMetricRules {
    private PendingSubmissionMetricRules() {}

    public static PendingSubmissionMetricValidator defaultPendingSubmissionMetricValidator() {
        return new PendingSubmissionMetricValidator(
                new ArrayList<>(List.of(
                        new PendingSubmissionMetricUpdatedAtRangeRule(80, 86400),
                        new PendingSubmissionMetricLabelLengthRule(32),
                        new PendingSubmissionMetricCodeLengthRule(1000),
                        new PendingSubmissionMetricRequiredLabelRule("pending submission metric needs an entry"))));
    }
}
