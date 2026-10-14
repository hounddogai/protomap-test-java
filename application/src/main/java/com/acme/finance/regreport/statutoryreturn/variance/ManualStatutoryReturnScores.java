package com.acme.finance.regreport.statutoryreturn.variance;

public final class ManualStatutoryReturnScores {
    private ManualStatutoryReturnScores() {}

    /** Starts a manual statutory return score in status requested. */
    public static ManualStatutoryReturnScore newManualStatutoryReturnScore(String code, String label) {
        return new ManualStatutoryReturnScore(
                code,
                label,
                0.0,
                "",
                false,
                0,
                0,
                ManualStatutoryReturnScoreStatus.REQUESTED);
    }
}
