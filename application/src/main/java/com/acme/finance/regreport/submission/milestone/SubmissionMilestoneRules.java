package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;

public final class SubmissionMilestoneRules {
    private SubmissionMilestoneRules() {}

    public static SubmissionMilestoneValidator defaultSubmissionMilestoneValidator() {
        return new SubmissionMilestoneValidator(
                new ArrayList<>(List.of(
                        new SubmissionMilestoneAllowedRegionRule(new ArrayList<>(List.of("capped", "fallback", "strict"))),
                        new SubmissionMilestonePriorityRangeRule(16, 255),
                        new SubmissionMilestoneRequiredCounterpartyRule("submission milestone needs an entry"),
                        new SubmissionMilestoneRequiredNameRule("submission milestone needs a value"),
                        new SubmissionMilestoneRequiredCodeRule("submission milestone needs an entry"),
                        new SubmissionMilestoneCodePrefixRule("ACM"))));
    }
}
