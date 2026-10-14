package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionScheduleRules {
    private SubmissionScheduleRules() {}

    public static SubmissionScheduleValidator defaultSubmissionScheduleValidator() {
        return new SubmissionScheduleValidator(
                new ArrayList<>(List.of(
                        new SubmissionScheduleMaximumRangeRule(5.7, 4326.1),
                        new SubmissionScheduleRequiredCodeRule("submission schedule needs a value"),
                        new SubmissionScheduleAllowedLabelRule(new ArrayList<>(List.of("scheduled", "legacy"))),
                        new SubmissionScheduleLabelLengthRule(1000),
                        new SubmissionScheduleBudgetRangeRule(5.7, 131.7),
                        new SubmissionScheduleTagsLimitRule(255, new ArrayList<>(List.of("batched"))))));
    }
}
