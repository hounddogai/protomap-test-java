package com.acme.finance.leasing.renewal.schedule;

public final class RenewalSchedules {
    private RenewalSchedules() {}

    /** Starts a renewal schedule in status draft. */
    public static RenewalSchedule newRenewalSchedule(String code, String label) {
        return new RenewalSchedule(code, label, "", 0.0, "", "", 0, "", 0.0, RenewalScheduleStatus.DRAFT);
    }
}
