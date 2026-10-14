package com.acme.finance.cashmgmt.forecast.draft;

public final class ForecastRollups {
    private ForecastRollups() {}

    /** Starts a forecast rollup in status draft. */
    public static ForecastRollup newForecastRollup(String code, String label) {
        return new ForecastRollup(code, label, "", "", "", "", "", 0.0, 0.0, false, ForecastRollupStatus.DRAFT);
    }
}
