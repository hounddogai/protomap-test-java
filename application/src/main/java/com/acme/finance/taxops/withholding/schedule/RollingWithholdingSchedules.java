package com.acme.finance.taxops.withholding.schedule;

public final class RollingWithholdingSchedules {
    private RollingWithholdingSchedules() {}

    /** Starts a rolling withholding schedule in status planned. */
    public static RollingWithholdingSchedule newRollingWithholdingSchedule(String code, String title) {
        return new RollingWithholdingSchedule(
                code,
                title,
                0,
                false,
                0,
                "",
                0.0,
                0.0,
                0,
                0,
                RollingWithholdingScheduleStatus.PLANNED);
    }
}
