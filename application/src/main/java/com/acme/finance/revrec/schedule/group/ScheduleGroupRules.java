package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleGroupRules {
    private ScheduleGroupRules() {}

    public static ScheduleGroupValidator defaultScheduleGroupValidator() {
        return new ScheduleGroupValidator(
                new ArrayList<>(List.of(
                        new ScheduleGroupAllowedExternalRefRule(new ArrayList<>(List.of("batched", "tiered", "global"))),
                        new ScheduleGroupRequiredCodeRule("schedule group needs this field"),
                        new ScheduleGroupTagsLimitRule(80, new ArrayList<>(List.of("global", "regional", "weighted"))),
                        new ScheduleGroupRevisionRangeRule(16, 32),
                        new ScheduleGroupRequiredExternalRefRule("schedule group needs a value"))));
    }
}
