package com.acme.finance.credit.exposure.forecast;

public final class CappedExposureForecasts {
    private CappedExposureForecasts() {}

    /** Starts a capped exposure forecast in status draft. */
    public static CappedExposureForecast newCappedExposureForecast(String code, String label) {
        return new CappedExposureForecast(
                code,
                label,
                0,
                "",
                0,
                false,
                0.0,
                "",
                0,
                "",
                "",
                CappedExposureForecastStatus.DRAFT);
    }
}
