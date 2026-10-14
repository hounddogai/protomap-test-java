package com.acme.finance.regreport.statutoryreturn.estimate;

public final class StatutoryReturnSchedules {
    private StatutoryReturnSchedules() {}

    /** Starts a statutory return schedule in status created. */
    public static StatutoryReturnSchedule newStatutoryReturnSchedule(String code, String name) {
        return new StatutoryReturnSchedule(code, name, "", "", "", "", 0.0, "", StatutoryReturnScheduleStatus.CREATED);
    }
}
