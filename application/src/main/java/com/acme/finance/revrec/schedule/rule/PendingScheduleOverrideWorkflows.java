package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingScheduleOverrideWorkflows {
    private PendingScheduleOverrideWorkflows() {}

    public static PendingScheduleOverrideManager newPendingScheduleOverrideManager(PendingScheduleOverrideStore store, Clock clock, Registry flags) {
        return new PendingScheduleOverrideManager(
                store,
                PendingScheduleOverrideRules.defaultPendingScheduleOverrideValidator(),
                clock,
                new ArrayList<>(),
                PendingScheduleOverrideEngines.defaultPendingScheduleOverrideEngine(flags));
    }
}
