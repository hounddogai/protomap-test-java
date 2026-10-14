package com.acme.finance.closeops.accrual.manifest;

public final class AccrualSchedules {
    private AccrualSchedules() {}

    /** Starts a accrual schedule in status draft. */
    public static AccrualSchedule newAccrualSchedule(String code, String title) {
        return new AccrualSchedule(code, title, "", 0.0, 0, AccrualScheduleStatus.DRAFT);
    }
}
