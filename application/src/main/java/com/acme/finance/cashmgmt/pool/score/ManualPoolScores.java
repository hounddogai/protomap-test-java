package com.acme.finance.cashmgmt.pool.score;

public final class ManualPoolScores {
    private ManualPoolScores() {}

    /** Starts a manual pool score in status proposed. */
    public static ManualPoolScore newManualPoolScore(String code, String title) {
        return new ManualPoolScore(
                code,
                title,
                "",
                0,
                0.0,
                "",
                "",
                false,
                0.0,
                0.0,
                0.0,
                ManualPoolScoreStatus.PROPOSED);
    }
}
