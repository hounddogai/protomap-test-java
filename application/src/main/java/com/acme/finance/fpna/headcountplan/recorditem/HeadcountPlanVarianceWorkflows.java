package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanVarianceWorkflows {
    private HeadcountPlanVarianceWorkflows() {}

    public static HeadcountPlanVarianceWorkflow newHeadcountPlanVarianceWorkflow(HeadcountPlanVarianceStore store, Clock clock) {
        return new HeadcountPlanVarianceWorkflow(
                store,
                HeadcountPlanVarianceRules.defaultHeadcountPlanVarianceValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanVarianceEngines.defaultHeadcountPlanVarianceEngine());
    }
}
