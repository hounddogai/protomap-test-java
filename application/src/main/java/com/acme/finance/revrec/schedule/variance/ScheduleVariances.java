package com.acme.finance.revrec.schedule.variance;

public final class ScheduleVariances {
    private ScheduleVariances() {}

    /** Starts a schedule variance in status requested. */
    public static ScheduleVariance newScheduleVariance(String code, String name) {
        return new ScheduleVariance(code, name, 0.0, "", "", "", 0, "", 0.0, ScheduleVarianceStatus.REQUESTED);
    }
}
