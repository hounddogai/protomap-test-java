package com.acme.finance.fpna.driver.summary;

public final class PrimaryDriverSchedules {
    private PrimaryDriverSchedules() {}

    /** Starts a primary driver schedule in status proposed. */
    public static PrimaryDriverSchedule newPrimaryDriverSchedule(String code, String label) {
        return new PrimaryDriverSchedule(
                code,
                label,
                "",
                0.0,
                0.0,
                0.0,
                "",
                "",
                0.0,
                "",
                PrimaryDriverScheduleStatus.PROPOSED);
    }
}
