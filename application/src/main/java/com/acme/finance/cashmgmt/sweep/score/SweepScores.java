package com.acme.finance.cashmgmt.sweep.score;

public final class SweepScores {
    private SweepScores() {}

    /** Starts a sweep score in status requested. */
    public static SweepScore newSweepScore(String code, String name) {
        return new SweepScore(code, name, "", "", "", 0.0, 0, 0, 0.0, 0, SweepScoreStatus.REQUESTED);
    }
}
