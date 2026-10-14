package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackPerformanceObligationCycleWorkflows {
    private FallbackPerformanceObligationCycleWorkflows() {}

    public static FallbackPerformanceObligationCycleWorkflow newFallbackPerformanceObligationCycleWorkflow(FallbackPerformanceObligationCycleStore store, Clock clock, Registry flags) {
        return new FallbackPerformanceObligationCycleWorkflow(
                store,
                FallbackPerformanceObligationCycleRules.defaultFallbackPerformanceObligationCycleValidator(),
                clock,
                new ArrayList<>(),
                FallbackPerformanceObligationCycleEngines.defaultFallbackPerformanceObligationCycleEngine(flags));
    }
}
