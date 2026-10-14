package com.acme.finance.cashmgmt.forecast.reservation;

public final class ForecastTargets {
    private ForecastTargets() {}

    /** Starts a forecast target in status new. */
    public static ForecastTarget newForecastTarget(String code, String label) {
        return new ForecastTarget(code, label, 0.0, "", "", 0, 0, "", ForecastTargetStatus.NEW);
    }
}
