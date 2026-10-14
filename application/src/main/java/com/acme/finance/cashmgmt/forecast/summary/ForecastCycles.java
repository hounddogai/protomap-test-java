package com.acme.finance.cashmgmt.forecast.summary;

public final class ForecastCycles {
    private ForecastCycles() {}

    /** Starts a forecast cycle in status proposed. */
    public static ForecastCycle newForecastCycle(String code, String name) {
        return new ForecastCycle(code, name, false, 0, 0, 0.0, 0, "", 0, "", false, ForecastCycleStatus.PROPOSED);
    }
}
