package com.acme.finance.leasing.renewal.renewalschedule;

public final class StrictRenewalSchedules {
    private StrictRenewalSchedules() {}

    /** Starts a strict renewal schedule in status idle. */
    public static StrictRenewalSchedule newStrictRenewalSchedule(String code, String label) {
        return new StrictRenewalSchedule(code, label, 0, 0, "", 0.0, StrictRenewalScheduleStatus.IDLE);
    }
}
