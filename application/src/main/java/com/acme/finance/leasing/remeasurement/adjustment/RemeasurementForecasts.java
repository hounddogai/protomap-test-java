package com.acme.finance.leasing.remeasurement.adjustment;

public final class RemeasurementForecasts {
    private RemeasurementForecasts() {}

    /** Starts a remeasurement forecast in status idle. */
    public static RemeasurementForecast newRemeasurementForecast(String code, String title) {
        return new RemeasurementForecast(
                code,
                title,
                "",
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                0.0,
                0,
                RemeasurementForecastStatus.IDLE);
    }
}
