package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientPerformanceObligationProfileWorkflows {
    private LenientPerformanceObligationProfileWorkflows() {}

    public static LenientPerformanceObligationProfileManager newLenientPerformanceObligationProfileManager(LenientPerformanceObligationProfileStore store, Clock clock) {
        return new LenientPerformanceObligationProfileManager(
                store,
                LenientPerformanceObligationProfileRules.defaultLenientPerformanceObligationProfileValidator(),
                clock,
                new ArrayList<>(),
                LenientPerformanceObligationProfileEngines.defaultLenientPerformanceObligationProfileEngine());
    }
}
