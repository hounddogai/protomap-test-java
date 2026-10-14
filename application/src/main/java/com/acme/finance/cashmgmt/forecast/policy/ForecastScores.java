package com.acme.finance.cashmgmt.forecast.policy;

public final class ForecastScores {
    private ForecastScores() {}

    /** Starts a forecast score in status draft. */
    public static ForecastScore newForecastScore(String code, String name) {
        return new ForecastScore(code, name, 0, "", "", 0.0, "", "", false, 0, "", ForecastScoreStatus.DRAFT);
    }
}
