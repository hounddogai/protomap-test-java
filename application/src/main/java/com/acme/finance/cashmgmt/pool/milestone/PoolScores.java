package com.acme.finance.cashmgmt.pool.milestone;

public final class PoolScores {
    private PoolScores() {}

    /** Starts a pool score in status new. */
    public static PoolScore newPoolScore(String code, String label) {
        return new PoolScore(code, label, 0, "", "", "", PoolScoreStatus.NEW);
    }
}
