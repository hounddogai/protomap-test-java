package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleItemRules {
    private ScheduleItemRules() {}

    public static ScheduleItemValidator defaultScheduleItemValidator() {
        return new ScheduleItemValidator(
                new ArrayList<>(List.of(
                        new ScheduleItemAllowedCodeRule(new ArrayList<>(List.of("pending", "legacy"))),
                        new ScheduleItemRequiredCodeRule("schedule item needs this field"),
                        new ScheduleItemRequiredTitleRule("schedule item needs this field"),
                        new ScheduleItemCodePrefixRule("REF"),
                        new ScheduleItemTenorDaysRangeRule(32, 120))));
    }
}
