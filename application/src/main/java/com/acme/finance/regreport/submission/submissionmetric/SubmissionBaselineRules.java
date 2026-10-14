package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionBaselineRules {
    private SubmissionBaselineRules() {}

    public static SubmissionBaselineValidator defaultSubmissionBaselineValidator() {
        return new SubmissionBaselineValidator(
                new ArrayList<>(List.of(
                        new SubmissionBaselineInvoiceRefLengthRule(16),
                        new SubmissionBaselineRequiredCodeRule("submission baseline needs a value"),
                        new SubmissionBaselineRequiredSegmentRule("submission baseline needs an entry"),
                        new SubmissionBaselineRequiredLabelRule("submission baseline needs this field"),
                        new SubmissionBaselineRequiredInvoiceRefRule("submission baseline needs a value"),
                        new SubmissionBaselineRetriesRangeRule(32, 1000))));
    }
}
