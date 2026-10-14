package com.acme.finance.investor.nav.budget;

public final class NavSchedules {
    private NavSchedules() {}

    /** Starts a nav schedule in status requested. */
    public static NavSchedule newNavSchedule(String code, String title) {
        return new NavSchedule(code, title, "", "", 0.0, "", NavScheduleStatus.REQUESTED);
    }
}
