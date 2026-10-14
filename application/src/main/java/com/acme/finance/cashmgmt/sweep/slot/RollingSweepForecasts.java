package com.acme.finance.cashmgmt.sweep.slot;

public final class RollingSweepForecasts {
    private RollingSweepForecasts() {}

    /** Starts a rolling sweep forecast in status created. */
    public static RollingSweepForecast newRollingSweepForecast(String code, String name) {
        return new RollingSweepForecast(
                code,
                name,
                "",
                "",
                false,
                0.0,
                0,
                "",
                "",
                false,
                0,
                RollingSweepForecastStatus.CREATED);
    }
}
