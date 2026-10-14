package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseMilestoneWorkflows {
    private RightOfUseMilestoneWorkflows() {}

    public static RightOfUseMilestoneService newRightOfUseMilestoneService(RightOfUseMilestoneStore store, Clock clock) {
        return new RightOfUseMilestoneService(
                store,
                RightOfUseMilestoneRules.defaultRightOfUseMilestoneValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseMilestoneEngines.defaultRightOfUseMilestoneEngine());
    }
}
