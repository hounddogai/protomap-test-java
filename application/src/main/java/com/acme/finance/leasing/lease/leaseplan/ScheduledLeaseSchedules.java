package com.acme.finance.leasing.lease.leaseplan;

public final class ScheduledLeaseSchedules {
    private ScheduledLeaseSchedules() {}

    /** Starts a scheduled lease schedule in status requested. */
    public static ScheduledLeaseSchedule newScheduledLeaseSchedule(String code, String name) {
        return new ScheduledLeaseSchedule(code, name, 0.0, "", "", 0.0, ScheduledLeaseScheduleStatus.REQUESTED);
    }
}
