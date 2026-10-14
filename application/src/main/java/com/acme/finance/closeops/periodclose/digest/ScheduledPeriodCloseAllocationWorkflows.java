package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledPeriodCloseAllocationWorkflows {
    private ScheduledPeriodCloseAllocationWorkflows() {}

    public static ScheduledPeriodCloseAllocationWorkflow newScheduledPeriodCloseAllocationWorkflow(ScheduledPeriodCloseAllocationStore store, Clock clock) {
        return new ScheduledPeriodCloseAllocationWorkflow(
                store,
                ScheduledPeriodCloseAllocationRules.defaultScheduledPeriodCloseAllocationValidator(),
                clock,
                new ArrayList<>(),
                ScheduledPeriodCloseAllocationEngines.defaultScheduledPeriodCloseAllocationEngine());
    }
}
