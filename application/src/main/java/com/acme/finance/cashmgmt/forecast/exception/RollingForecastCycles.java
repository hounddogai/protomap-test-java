package com.acme.finance.cashmgmt.forecast.exception;

public final class RollingForecastCycles {
    private RollingForecastCycles() {}

    /** Starts a rolling forecast cycle in status draft. */
    public static RollingForecastCycle newRollingForecastCycle(String code, String title) {
        return new RollingForecastCycle(code, title, false, 0, false, RollingForecastCycleStatus.DRAFT);
    }
}
