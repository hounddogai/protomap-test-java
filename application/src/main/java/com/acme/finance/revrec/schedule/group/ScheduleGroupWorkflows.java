package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduleGroupWorkflows {
    private ScheduleGroupWorkflows() {}

    public static ScheduleGroupCoordinator newScheduleGroupCoordinator(ScheduleGroupStore store, Clock clock) {
        return new ScheduleGroupCoordinator(
                store,
                ScheduleGroupRules.defaultScheduleGroupValidator(),
                clock,
                new ArrayList<>(),
                ScheduleGroupEngines.defaultScheduleGroupEngine());
    }
}
