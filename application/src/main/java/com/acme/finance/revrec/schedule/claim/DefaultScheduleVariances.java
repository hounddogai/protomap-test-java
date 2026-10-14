package com.acme.finance.revrec.schedule.claim;

public final class DefaultScheduleVariances {
    private DefaultScheduleVariances() {}

    /** Starts a default schedule variance in status planned. */
    public static DefaultScheduleVariance newDefaultScheduleVariance(String code, String title) {
        return new DefaultScheduleVariance(
                code,
                title,
                0,
                0.0,
                0,
                0,
                "",
                "",
                "",
                "",
                DefaultScheduleVarianceStatus.PLANNED);
    }
}
