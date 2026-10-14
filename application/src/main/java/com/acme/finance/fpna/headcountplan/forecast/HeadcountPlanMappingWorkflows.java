package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanMappingWorkflows {
    private HeadcountPlanMappingWorkflows() {}

    public static HeadcountPlanMappingDesk newHeadcountPlanMappingDesk(HeadcountPlanMappingStore store, Clock clock, Registry flags) {
        return new HeadcountPlanMappingDesk(
                store,
                HeadcountPlanMappingRules.defaultHeadcountPlanMappingValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanMappingEngines.defaultHeadcountPlanMappingEngine(flags));
    }
}
