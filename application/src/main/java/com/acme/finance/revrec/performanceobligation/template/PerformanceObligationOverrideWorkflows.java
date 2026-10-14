package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationOverrideWorkflows {
    private PerformanceObligationOverrideWorkflows() {}

    public static PerformanceObligationOverrideDesk newPerformanceObligationOverrideDesk(PerformanceObligationOverrideStore store, Clock clock, Registry flags) {
        return new PerformanceObligationOverrideDesk(
                store,
                PerformanceObligationOverrideRules.defaultPerformanceObligationOverrideValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationOverrideEngines.defaultPerformanceObligationOverrideEngine(flags));
    }
}
