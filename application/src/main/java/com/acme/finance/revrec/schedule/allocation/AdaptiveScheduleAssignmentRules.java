package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveScheduleAssignmentRules {
    private AdaptiveScheduleAssignmentRules() {}

    public static AdaptiveScheduleAssignmentValidator defaultAdaptiveScheduleAssignmentValidator() {
        return new AdaptiveScheduleAssignmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveScheduleAssignmentScoreRangeRule(3.4, 2800.2),
                        new AdaptiveScheduleAssignmentCodePrefixRule("REF"),
                        new AdaptiveScheduleAssignmentRequiredTitleRule("adaptive schedule assignment needs an entry"))));
    }
}
