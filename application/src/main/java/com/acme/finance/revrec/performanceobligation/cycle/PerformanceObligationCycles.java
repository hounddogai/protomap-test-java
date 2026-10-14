package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.HashMap;

public final class PerformanceObligationCycles {
    private PerformanceObligationCycles() {}

    /** Starts a performance obligation cycle in status requested. */
    public static PerformanceObligationCycle newPerformanceObligationCycle(String code, String title) {
        return new PerformanceObligationCycle(
                code,
                title,
                "",
                0.0,
                "",
                new HashMap<>(),
                "",
                PerformanceObligationCycleStatus.REQUESTED);
    }
}
