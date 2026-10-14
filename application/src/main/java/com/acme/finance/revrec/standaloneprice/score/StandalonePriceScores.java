package com.acme.finance.revrec.standaloneprice.score;

public final class StandalonePriceScores {
    private StandalonePriceScores() {}

    /** Starts a standalone price score in status planned. */
    public static StandalonePriceScore newStandalonePriceScore(String code, String title) {
        return new StandalonePriceScore(code, title, 0.0, 0.0, "", StandalonePriceScoreStatus.PLANNED);
    }
}
