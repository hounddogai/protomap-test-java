package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduleOverrideWorkflows {
    private ScheduleOverrideWorkflows() {}

    public static ScheduleOverrideCoordinator newScheduleOverrideCoordinator(ScheduleOverrideStore store, Clock clock, Registry flags) {
        return new ScheduleOverrideCoordinator(
                store,
                ScheduleOverrideRules.defaultScheduleOverrideValidator(),
                clock,
                new ArrayList<>(),
                ScheduleOverrideEngines.defaultScheduleOverrideEngine(flags));
    }
}
