package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalPlanVersionThresholdWorkflows {
    private GlobalPlanVersionThresholdWorkflows() {}

    public static GlobalPlanVersionThresholdService newGlobalPlanVersionThresholdService(GlobalPlanVersionThresholdStore store, Clock clock) {
        return new GlobalPlanVersionThresholdService(
                store,
                GlobalPlanVersionThresholdRules.defaultGlobalPlanVersionThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
