package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledVarianceThresholdWorkflows {
    private ScheduledVarianceThresholdWorkflows() {}

    public static ScheduledVarianceThresholdService newScheduledVarianceThresholdService(ScheduledVarianceThresholdStore store, Clock clock) {
        return new ScheduledVarianceThresholdService(
                store,
                ScheduledVarianceThresholdRules.defaultScheduledVarianceThresholdValidator(),
                clock,
                new ArrayList<>(),
                ScheduledVarianceThresholdEngines.defaultScheduledVarianceThresholdEngine());
    }
}
