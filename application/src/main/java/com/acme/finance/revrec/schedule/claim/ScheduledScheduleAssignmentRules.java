package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledScheduleAssignmentRules {
    private ScheduledScheduleAssignmentRules() {}

    public static ScheduledScheduleAssignmentValidator defaultScheduledScheduleAssignmentValidator() {
        return new ScheduledScheduleAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledScheduleAssignmentRequiredCodeRule("scheduled schedule assignment needs this field"),
                        new ScheduledScheduleAssignmentRequiredNameRule("scheduled schedule assignment needs an entry"),
                        new ScheduledScheduleAssignmentCodeLengthRule(1000),
                        new ScheduledScheduleAssignmentSourceLengthRule(3600),
                        new ScheduledScheduleAssignmentRequiredGlAccountRule("scheduled schedule assignment needs a value"),
                        new ScheduledScheduleAssignmentNameLengthRule(16))));
    }
}
