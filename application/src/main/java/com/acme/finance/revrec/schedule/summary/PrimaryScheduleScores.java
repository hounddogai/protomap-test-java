package com.acme.finance.revrec.schedule.summary;

public final class PrimaryScheduleScores {
    private PrimaryScheduleScores() {}

    /** Starts a primary schedule score in status created. */
    public static PrimaryScheduleScore newPrimaryScheduleScore(String code, String name) {
        return new PrimaryScheduleScore(code, name, 0, "", "", 0, 0.0, "", "", PrimaryScheduleScoreStatus.CREATED);
    }
}
