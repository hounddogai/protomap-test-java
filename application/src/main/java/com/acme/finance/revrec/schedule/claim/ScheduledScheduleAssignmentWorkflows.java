package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledScheduleAssignmentWorkflows {
    private ScheduledScheduleAssignmentWorkflows() {}

    public static ScheduledScheduleAssignmentDesk newScheduledScheduleAssignmentDesk(ScheduledScheduleAssignmentStore store, Clock clock, Registry flags) {
        return new ScheduledScheduleAssignmentDesk(
                store,
                ScheduledScheduleAssignmentRules.defaultScheduledScheduleAssignmentValidator(),
                clock,
                new ArrayList<>(),
                ScheduledScheduleAssignmentEngines.defaultScheduledScheduleAssignmentEngine(flags));
    }
}
