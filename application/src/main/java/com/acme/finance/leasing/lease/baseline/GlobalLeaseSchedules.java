package com.acme.finance.leasing.lease.baseline;

public final class GlobalLeaseSchedules {
    private GlobalLeaseSchedules() {}

    /** Starts a global lease schedule in status new. */
    public static GlobalLeaseSchedule newGlobalLeaseSchedule(String code, String label) {
        return new GlobalLeaseSchedule(code, label, 0.0, 0.0, false, "", 0.0, "", GlobalLeaseScheduleStatus.NEW);
    }
}
