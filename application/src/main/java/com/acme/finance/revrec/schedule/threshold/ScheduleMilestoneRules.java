package com.acme.finance.revrec.schedule.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleMilestoneRules {
    private ScheduleMilestoneRules() {}

    public static ScheduleMilestoneValidator defaultScheduleMilestoneValidator() {
        return new ScheduleMilestoneValidator(
                new ArrayList<>(List.of(
                        new ScheduleMilestoneCodeLengthRule(32),
                        new ScheduleMilestoneContactEmailLengthRule(120),
                        new ScheduleMilestoneRequiredReviewerRule("schedule milestone needs this field"),
                        new ScheduleMilestoneLabelLengthRule(86400),
                        new ScheduleMilestoneCodePrefixRule("REF"),
                        new ScheduleMilestoneReviewerLengthRule(3600))));
    }
}
