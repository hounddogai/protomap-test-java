package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionMetricRules {
    private SubmissionMetricRules() {}

    public static SubmissionMetricValidator defaultSubmissionMetricValidator() {
        return new SubmissionMetricValidator(
                new ArrayList<>(List.of(
                        new SubmissionMetricCodeLengthRule(3600),
                        new SubmissionMetricAllowedLabelRule(new ArrayList<>(List.of("batched"))),
                        new SubmissionMetricRequiredNotesRule("submission metric needs an entry"),
                        new SubmissionMetricRequiredOwnerIdRule("submission metric needs an entry"))));
    }
}
