package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.HashMap;

public final class StrictPerformanceObligationCheckpoints {
    private StrictPerformanceObligationCheckpoints() {}

    /** Starts a strict performance obligation checkpoint in status created. */
    public static StrictPerformanceObligationCheckpoint newStrictPerformanceObligationCheckpoint(String code, String title) {
        return new StrictPerformanceObligationCheckpoint(
                code,
                title,
                0.0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                StrictPerformanceObligationCheckpointStatus.CREATED);
    }
}
