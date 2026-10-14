package com.acme.finance.revrec.schedule.rollup;

public final class AdaptiveScheduleVariances {
    private AdaptiveScheduleVariances() {}

    /** Starts a adaptive schedule variance in status proposed. */
    public static AdaptiveScheduleVariance newAdaptiveScheduleVariance(String code, String label) {
        return new AdaptiveScheduleVariance(
                code,
                label,
                0.0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                0,
                AdaptiveScheduleVarianceStatus.PROPOSED);
    }
}
