package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanMilestoneWorkflows {
    private HeadcountPlanMilestoneWorkflows() {}

    public static HeadcountPlanMilestoneCoordinator newHeadcountPlanMilestoneCoordinator(HeadcountPlanMilestoneStore store, Clock clock) {
        return new HeadcountPlanMilestoneCoordinator(
                store,
                HeadcountPlanMilestoneRules.defaultHeadcountPlanMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
