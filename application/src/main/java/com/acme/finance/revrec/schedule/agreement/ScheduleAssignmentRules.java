package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleAssignmentRules {
    private ScheduleAssignmentRules() {}

    public static ScheduleAssignmentValidator defaultScheduleAssignmentValidator() {
        return new ScheduleAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduleAssignmentRequiredLabelRule("schedule assignment needs this field"),
                        new ScheduleAssignmentValueDateRangeRule(64, 86400),
                        new ScheduleAssignmentRequiredLedgerCodeRule("schedule assignment needs a value"))));
    }
}
