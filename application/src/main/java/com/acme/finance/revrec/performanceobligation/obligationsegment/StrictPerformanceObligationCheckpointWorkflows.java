package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictPerformanceObligationCheckpointWorkflows {
    private StrictPerformanceObligationCheckpointWorkflows() {}

    public static StrictPerformanceObligationCheckpointDesk newStrictPerformanceObligationCheckpointDesk(StrictPerformanceObligationCheckpointStore store, Clock clock) {
        return new StrictPerformanceObligationCheckpointDesk(
                store,
                StrictPerformanceObligationCheckpointRules.defaultStrictPerformanceObligationCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
