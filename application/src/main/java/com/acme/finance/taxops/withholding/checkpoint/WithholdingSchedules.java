package com.acme.finance.taxops.withholding.checkpoint;

public final class WithholdingSchedules {
    private WithholdingSchedules() {}

    /** Starts a withholding schedule in status proposed. */
    public static WithholdingSchedule newWithholdingSchedule(String code, String label) {
        return new WithholdingSchedule(code, label, "", 0.0, 0, 0, "", "", 0.0, "", WithholdingScheduleStatus.PROPOSED);
    }
}
