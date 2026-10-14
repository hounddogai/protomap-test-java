package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseMilestoneWorkflows {
    private LeaseMilestoneWorkflows() {}

    public static LeaseMilestoneService newLeaseMilestoneService(LeaseMilestoneStore store, Clock clock) {
        return new LeaseMilestoneService(
                store,
                LeaseMilestoneRules.defaultLeaseMilestoneValidator(),
                clock,
                new ArrayList<>(),
                LeaseMilestoneEngines.defaultLeaseMilestoneEngine());
    }
}
