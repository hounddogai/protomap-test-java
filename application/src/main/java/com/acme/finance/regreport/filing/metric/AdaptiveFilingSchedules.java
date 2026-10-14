package com.acme.finance.regreport.filing.metric;

public final class AdaptiveFilingSchedules {
    private AdaptiveFilingSchedules() {}

    /** Starts a adaptive filing schedule in status proposed. */
    public static AdaptiveFilingSchedule newAdaptiveFilingSchedule(String code, String label) {
        return new AdaptiveFilingSchedule(
                code,
                label,
                0.0,
                "",
                "",
                0,
                0,
                "",
                0.0,
                AdaptiveFilingScheduleStatus.PROPOSED);
    }
}
