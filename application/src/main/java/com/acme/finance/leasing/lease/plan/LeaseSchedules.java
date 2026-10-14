package com.acme.finance.leasing.lease.plan;

public final class LeaseSchedules {
    private LeaseSchedules() {}

    /** Starts a lease schedule in status proposed. */
    public static LeaseSchedule newLeaseSchedule(String code, String label) {
        return new LeaseSchedule(code, label, "", "", "", "", "", 0.0, LeaseScheduleStatus.PROPOSED);
    }
}
