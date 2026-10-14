package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class SchedulePreferenceRules {
    private SchedulePreferenceRules() {}

    public static SchedulePreferenceValidator defaultSchedulePreferenceValidator() {
        return new SchedulePreferenceValidator(
                new ArrayList<>(List.of(
                        new SchedulePreferenceRequiredRegionRule("schedule preference needs this field"),
                        new SchedulePreferencePriorityRangeRule(255, 255),
                        new SchedulePreferenceRequiredCodeRule("schedule preference needs this field"))));
    }
}
