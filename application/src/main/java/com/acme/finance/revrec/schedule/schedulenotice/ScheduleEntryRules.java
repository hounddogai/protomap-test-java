package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleEntryRules {
    private ScheduleEntryRules() {}

    public static ScheduleEntryValidator defaultScheduleEntryValidator() {
        return new ScheduleEntryValidator(
                new ArrayList<>(List.of(
                        new ScheduleEntryCreatedAtRangeRule(120, 120),
                        new ScheduleEntryTitleLengthRule(255),
                        new ScheduleEntryExternalRefLengthRule(1000),
                        new ScheduleEntryCodePrefixRule("X"))));
    }
}
