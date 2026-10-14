package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleTargetRules {
    private ScheduleTargetRules() {}

    public static ScheduleTargetValidator defaultScheduleTargetValidator() {
        return new ScheduleTargetValidator(
                new ArrayList<>(List.of(
                        new ScheduleTargetSequenceRangeRule(3600, 86400),
                        new ScheduleTargetAllowedCodeRule(new ArrayList<>(List.of("primary", "rolling", "rolling"))),
                        new ScheduleTargetInterestRateRangeRule(4.1, 2653.8))));
    }
}
