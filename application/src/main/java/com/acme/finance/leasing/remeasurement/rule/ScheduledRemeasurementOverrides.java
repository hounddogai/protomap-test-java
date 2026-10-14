package com.acme.finance.leasing.remeasurement.rule;

public final class ScheduledRemeasurementOverrides {
    private ScheduledRemeasurementOverrides() {}

    /** Starts a scheduled remeasurement override in status created. */
    public static ScheduledRemeasurementOverride newScheduledRemeasurementOverride(String code, String name) {
        return new ScheduledRemeasurementOverride(
                code,
                name,
                false,
                0.0,
                0,
                0.0,
                0.0,
                "",
                ScheduledRemeasurementOverrideStatus.CREATED);
    }
}
