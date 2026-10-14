package com.acme.finance.revrec.standaloneprice.score;

public final class PrimaryStandalonePriceScores {
    private PrimaryStandalonePriceScores() {}

    /** Starts a primary standalone price score in status new. */
    public static PrimaryStandalonePriceScore newPrimaryStandalonePriceScore(String code, String label) {
        return new PrimaryStandalonePriceScore(
                code,
                label,
                "",
                0,
                false,
                0,
                0,
                0.0,
                PrimaryStandalonePriceScoreStatus.NEW);
    }
}
