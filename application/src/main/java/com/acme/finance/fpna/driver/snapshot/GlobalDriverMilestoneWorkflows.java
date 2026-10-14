package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalDriverMilestoneWorkflows {
    private GlobalDriverMilestoneWorkflows() {}

    public static GlobalDriverMilestoneManager newGlobalDriverMilestoneManager(GlobalDriverMilestoneStore store, Clock clock) {
        return new GlobalDriverMilestoneManager(
                store,
                GlobalDriverMilestoneRules.defaultGlobalDriverMilestoneValidator(),
                clock,
                new ArrayList<>(),
                GlobalDriverMilestoneEngines.defaultGlobalDriverMilestoneEngine());
    }
}
