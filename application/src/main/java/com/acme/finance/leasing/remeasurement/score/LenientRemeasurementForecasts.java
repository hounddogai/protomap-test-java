package com.acme.finance.leasing.remeasurement.score;

public final class LenientRemeasurementForecasts {
    private LenientRemeasurementForecasts() {}

    /** Starts a lenient remeasurement forecast in status draft. */
    public static LenientRemeasurementForecast newLenientRemeasurementForecast(String code, String name) {
        return new LenientRemeasurementForecast(
                code,
                name,
                0,
                false,
                0,
                0.0,
                "",
                "",
                0.0,
                LenientRemeasurementForecastStatus.DRAFT);
    }
}
