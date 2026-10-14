package com.acme.finance.leasing.remeasurement.rollup;

public final class RemeasurementSchedules {
    private RemeasurementSchedules() {}

    /** Starts a remeasurement schedule in status idle. */
    public static RemeasurementSchedule newRemeasurementSchedule(String code, String title) {
        return new RemeasurementSchedule(code, title, false, "", 0.0, "", "", RemeasurementScheduleStatus.IDLE);
    }
}
