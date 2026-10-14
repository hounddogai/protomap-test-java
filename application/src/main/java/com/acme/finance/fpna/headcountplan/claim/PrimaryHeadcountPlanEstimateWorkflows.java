package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryHeadcountPlanEstimateWorkflows {
    private PrimaryHeadcountPlanEstimateWorkflows() {}

    public static PrimaryHeadcountPlanEstimateWorkflow newPrimaryHeadcountPlanEstimateWorkflow(PrimaryHeadcountPlanEstimateStore store, Clock clock) {
        return new PrimaryHeadcountPlanEstimateWorkflow(
                store,
                PrimaryHeadcountPlanEstimateRules.defaultPrimaryHeadcountPlanEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
