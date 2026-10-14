package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingRightOfUseMilestoneWorkflows {
    private RollingRightOfUseMilestoneWorkflows() {}

    public static RollingRightOfUseMilestoneCoordinator newRollingRightOfUseMilestoneCoordinator(RollingRightOfUseMilestoneStore store, Clock clock, Registry flags) {
        return new RollingRightOfUseMilestoneCoordinator(
                store,
                RollingRightOfUseMilestoneRules.defaultRollingRightOfUseMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RollingRightOfUseMilestoneEngines.defaultRollingRightOfUseMilestoneEngine(flags));
    }
}
