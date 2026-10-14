package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationWindowWorkflows {
    private PerformanceObligationWindowWorkflows() {}

    public static PerformanceObligationWindowManager newPerformanceObligationWindowManager(PerformanceObligationWindowStore store, Clock clock, Registry flags) {
        return new PerformanceObligationWindowManager(
                store,
                PerformanceObligationWindowRules.defaultPerformanceObligationWindowValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationWindowEngines.defaultPerformanceObligationWindowEngine(flags));
    }
}
