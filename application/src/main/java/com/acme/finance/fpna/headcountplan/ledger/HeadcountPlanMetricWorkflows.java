package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanMetricWorkflows {
    private HeadcountPlanMetricWorkflows() {}

    public static HeadcountPlanMetricDesk newHeadcountPlanMetricDesk(HeadcountPlanMetricStore store, Clock clock, Registry flags) {
        return new HeadcountPlanMetricDesk(
                store,
                HeadcountPlanMetricRules.defaultHeadcountPlanMetricValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanMetricEngines.defaultHeadcountPlanMetricEngine(flags));
    }
}
