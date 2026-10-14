package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanRollupWorkflows {
    private HeadcountPlanRollupWorkflows() {}

    public static HeadcountPlanRollupDesk newHeadcountPlanRollupDesk(HeadcountPlanRollupStore store, Clock clock) {
        return new HeadcountPlanRollupDesk(
                store,
                HeadcountPlanRollupRules.defaultHeadcountPlanRollupValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanRollupEngines.defaultHeadcountPlanRollupEngine());
    }
}
