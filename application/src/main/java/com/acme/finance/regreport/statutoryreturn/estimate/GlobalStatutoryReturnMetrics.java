package com.acme.finance.regreport.statutoryreturn.estimate;

public final class GlobalStatutoryReturnMetrics {
    private GlobalStatutoryReturnMetrics() {}

    /** Starts a global statutory return metric in status idle. */
    public static GlobalStatutoryReturnMetric newGlobalStatutoryReturnMetric(String code, String label) {
        return new GlobalStatutoryReturnMetric(
                code,
                label,
                "",
                false,
                0,
                "",
                0,
                0,
                "",
                "",
                GlobalStatutoryReturnMetricStatus.IDLE);
    }
}
