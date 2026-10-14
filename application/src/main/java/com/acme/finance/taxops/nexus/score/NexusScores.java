package com.acme.finance.taxops.nexus.score;

public final class NexusScores {
    private NexusScores() {}

    /** Starts a nexus score in status idle. */
    public static NexusScore newNexusScore(String code, String title) {
        return new NexusScore(code, title, 0.0, 0, "", 0, NexusScoreStatus.IDLE);
    }
}
