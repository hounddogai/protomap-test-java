package com.acme.finance.regreport.statutoryreturn.variance;

public final class PendingStatutoryReturnScores {
    private PendingStatutoryReturnScores() {}

    /** Starts a pending statutory return score in status created. */
    public static PendingStatutoryReturnScore newPendingStatutoryReturnScore(String code, String name) {
        return new PendingStatutoryReturnScore(
                code,
                name,
                0,
                0.0,
                "",
                "",
                0,
                false,
                0,
                PendingStatutoryReturnScoreStatus.CREATED);
    }
}
