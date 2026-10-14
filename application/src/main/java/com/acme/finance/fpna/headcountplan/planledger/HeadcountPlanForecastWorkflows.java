package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanForecastWorkflows {
    private HeadcountPlanForecastWorkflows() {}

    public static HeadcountPlanForecastManager newHeadcountPlanForecastManager(HeadcountPlanForecastStore store, Clock clock, Registry flags) {
        return new HeadcountPlanForecastManager(
                store,
                HeadcountPlanForecastRules.defaultHeadcountPlanForecastValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanForecastEngines.defaultHeadcountPlanForecastEngine(flags));
    }
}
