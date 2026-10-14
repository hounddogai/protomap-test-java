package com.acme.finance.credit.collateral.forecast;

public final class CollateralForecasts {
    private CollateralForecasts() {}

    /** Starts a collateral forecast in status draft. */
    public static CollateralForecast newCollateralForecast(String code, String title) {
        return new CollateralForecast(code, title, "", 0, "", 0, 0.0, CollateralForecastStatus.DRAFT);
    }
}
