package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationSegmentWorkflows {
    private PerformanceObligationSegmentWorkflows() {}

    public static PerformanceObligationSegmentDesk newPerformanceObligationSegmentDesk(PerformanceObligationSegmentStore store, Clock clock, Registry flags) {
        return new PerformanceObligationSegmentDesk(
                store,
                PerformanceObligationSegmentRules.defaultPerformanceObligationSegmentValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationSegmentEngines.defaultPerformanceObligationSegmentEngine(flags));
    }
}
