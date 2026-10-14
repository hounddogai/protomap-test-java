package com.acme.finance.taxops.taxlot.forecast;

public final class FallbackTaxLotForecasts {
    private FallbackTaxLotForecasts() {}

    /** Starts a fallback tax lot forecast in status draft. */
    public static FallbackTaxLotForecast newFallbackTaxLotForecast(String code, String title) {
        return new FallbackTaxLotForecast(code, title, 0, 0.0, 0, "", "", 0, 0, "", FallbackTaxLotForecastStatus.DRAFT);
    }
}
