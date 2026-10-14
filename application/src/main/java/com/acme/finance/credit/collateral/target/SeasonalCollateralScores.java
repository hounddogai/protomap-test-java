package com.acme.finance.credit.collateral.target;

public final class SeasonalCollateralScores {
    private SeasonalCollateralScores() {}

    /** Starts a seasonal collateral score in status idle. */
    public static SeasonalCollateralScore newSeasonalCollateralScore(String code, String name) {
        return new SeasonalCollateralScore(code, name, 0, "", 0, "", 0.0, "", 0, 0, SeasonalCollateralScoreStatus.IDLE);
    }
}
