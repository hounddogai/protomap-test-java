package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledAllocationDigestWorkflows {
    private ScheduledAllocationDigestWorkflows() {}

    public static ScheduledAllocationDigestWorkflow newScheduledAllocationDigestWorkflow(ScheduledAllocationDigestStore store, Clock clock, Registry flags) {
        return new ScheduledAllocationDigestWorkflow(
                store,
                ScheduledAllocationDigestRules.defaultScheduledAllocationDigestValidator(),
                clock,
                new ArrayList<>(),
                ScheduledAllocationDigestEngines.defaultScheduledAllocationDigestEngine(flags));
    }
}
