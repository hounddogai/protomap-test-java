package com.acme.finance.revrec.contract.score;

public final class PendingContractScores {
    private PendingContractScores() {}

    /** Starts a pending contract score in status idle. */
    public static PendingContractScore newPendingContractScore(String code, String title) {
        return new PendingContractScore(code, title, "", "", 0, 0, 0, "", 0.0, 0.0, PendingContractScoreStatus.IDLE);
    }
}
