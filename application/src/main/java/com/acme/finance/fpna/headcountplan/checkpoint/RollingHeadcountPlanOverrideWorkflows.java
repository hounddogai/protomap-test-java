package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingHeadcountPlanOverrideWorkflows {
    private RollingHeadcountPlanOverrideWorkflows() {}

    public static RollingHeadcountPlanOverrideManager newRollingHeadcountPlanOverrideManager(RollingHeadcountPlanOverrideStore store, Clock clock) {
        return new RollingHeadcountPlanOverrideManager(
                store,
                RollingHeadcountPlanOverrideRules.defaultRollingHeadcountPlanOverrideValidator(),
                clock,
                new ArrayList<>(),
                RollingHeadcountPlanOverrideEngines.defaultRollingHeadcountPlanOverrideEngine());
    }
}
