package com.acme.finance.credit.collateral.baseline;

public final class CollateralScores {
    private CollateralScores() {}

    /** Starts a collateral score in status created. */
    public static CollateralScore newCollateralScore(String code, String name) {
        return new CollateralScore(code, name, 0, "", "", "", "", 0.0, 0, "", CollateralScoreStatus.CREATED);
    }
}
