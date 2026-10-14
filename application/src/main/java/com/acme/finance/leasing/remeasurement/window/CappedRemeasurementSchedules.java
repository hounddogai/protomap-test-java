package com.acme.finance.leasing.remeasurement.window;

public final class CappedRemeasurementSchedules {
    private CappedRemeasurementSchedules() {}

    /** Starts a capped remeasurement schedule in status idle. */
    public static CappedRemeasurementSchedule newCappedRemeasurementSchedule(String code, String title) {
        return new CappedRemeasurementSchedule(code, title, 0, 0, 0, CappedRemeasurementScheduleStatus.IDLE);
    }
}
