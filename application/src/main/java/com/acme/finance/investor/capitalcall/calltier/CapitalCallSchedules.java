package com.acme.finance.investor.capitalcall.calltier;

public final class CapitalCallSchedules {
    private CapitalCallSchedules() {}

    /** Starts a capital call schedule in status draft. */
    public static CapitalCallSchedule newCapitalCallSchedule(String code, String label) {
        return new CapitalCallSchedule(
                code,
                label,
                "",
                "",
                0.0,
                "",
                0.0,
                0.0,
                false,
                0,
                0.0,
                CapitalCallScheduleStatus.DRAFT);
    }
}
