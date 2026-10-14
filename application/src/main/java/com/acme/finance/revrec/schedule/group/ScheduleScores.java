package com.acme.finance.revrec.schedule.group;

public final class ScheduleScores {
    private ScheduleScores() {}

    /** Starts a schedule score in status requested. */
    public static ScheduleScore newScheduleScore(String code, String title) {
        return new ScheduleScore(code, title, 0.0, 0, 0.0, ScheduleScoreStatus.REQUESTED);
    }
}
