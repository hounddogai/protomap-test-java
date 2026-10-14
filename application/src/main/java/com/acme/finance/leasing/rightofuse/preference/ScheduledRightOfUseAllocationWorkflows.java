package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledRightOfUseAllocationWorkflows {
    private ScheduledRightOfUseAllocationWorkflows() {}

    public static ScheduledRightOfUseAllocationManager newScheduledRightOfUseAllocationManager(ScheduledRightOfUseAllocationStore store, Clock clock) {
        return new ScheduledRightOfUseAllocationManager(
                store,
                ScheduledRightOfUseAllocationRules.defaultScheduledRightOfUseAllocationValidator(),
                clock,
                new ArrayList<>(),
                ScheduledRightOfUseAllocationEngines.defaultScheduledRightOfUseAllocationEngine());
    }
}
