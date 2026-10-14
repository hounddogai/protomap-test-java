package com.acme.finance.credit.collateral.estimate;

public final class ScheduledCollateralScores {
    private ScheduledCollateralScores() {}

    /** Starts a scheduled collateral score in status planned. */
    public static ScheduledCollateralScore newScheduledCollateralScore(String code, String title) {
        return new ScheduledCollateralScore(code, title, "", 0.0, "", ScheduledCollateralScoreStatus.PLANNED);
    }
}
