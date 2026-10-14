package com.acme.finance.revrec.performanceobligation.preference;

public final class PerformanceObligationCheckpoints {
    private PerformanceObligationCheckpoints() {}

    /** Starts a performance obligation checkpoint in status idle. */
    public static PerformanceObligationCheckpoint newPerformanceObligationCheckpoint(String code, String title) {
        return new PerformanceObligationCheckpoint(
                code,
                title,
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                "",
                0,
                false,
                PerformanceObligationCheckpointStatus.IDLE);
    }
}
