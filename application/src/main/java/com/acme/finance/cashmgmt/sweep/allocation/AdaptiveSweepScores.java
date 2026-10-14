package com.acme.finance.cashmgmt.sweep.allocation;

public final class AdaptiveSweepScores {
    private AdaptiveSweepScores() {}

    /** Starts a adaptive sweep score in status idle. */
    public static AdaptiveSweepScore newAdaptiveSweepScore(String code, String label) {
        return new AdaptiveSweepScore(code, label, 0, "", "", AdaptiveSweepScoreStatus.IDLE);
    }
}
