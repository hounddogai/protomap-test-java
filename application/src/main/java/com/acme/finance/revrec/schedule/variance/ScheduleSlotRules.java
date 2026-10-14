package com.acme.finance.revrec.schedule.variance;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSlotRules {
    private ScheduleSlotRules() {}

    public static ScheduleSlotValidator defaultScheduleSlotValidator() {
        return new ScheduleSlotValidator(
                new ArrayList<>(List.of(
                        new ScheduleSlotAllowedExternalRefRule(new ArrayList<>()),
                        new ScheduleSlotRequiredNameRule("schedule slot needs this field"),
                        new ScheduleSlotUpdatedAtRangeRule(3600, 86400),
                        new ScheduleSlotCodePrefixRule("Q"),
                        new ScheduleSlotExternalRefLengthRule(32))));
    }
}
