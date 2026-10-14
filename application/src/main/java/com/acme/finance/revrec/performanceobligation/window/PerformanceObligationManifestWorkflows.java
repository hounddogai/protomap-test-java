package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationManifestWorkflows {
    private PerformanceObligationManifestWorkflows() {}

    public static PerformanceObligationManifestDesk newPerformanceObligationManifestDesk(PerformanceObligationManifestStore store, Clock clock, Registry flags) {
        return new PerformanceObligationManifestDesk(
                store,
                PerformanceObligationManifestRules.defaultPerformanceObligationManifestValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationManifestEngines.defaultPerformanceObligationManifestEngine(flags));
    }
}
