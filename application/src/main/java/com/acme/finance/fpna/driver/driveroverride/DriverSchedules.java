package com.acme.finance.fpna.driver.driveroverride;

public final class DriverSchedules {
    private DriverSchedules() {}

    /** Starts a driver schedule in status idle. */
    public static DriverSchedule newDriverSchedule(String code, String label) {
        return new DriverSchedule(code, label, 0, 0.0, 0, "", 0, 0, 0, 0, "", DriverScheduleStatus.IDLE);
    }
}
