package com.acme.finance.cashmgmt.forecast.draft;

public final class ForecastGroups {
    private ForecastGroups() {}

    /** Starts a forecast group in status draft. */
    public static ForecastGroup newForecastGroup(String code, String label) {
        return new ForecastGroup(code, label, 0.0, "", 0, 0, 0.0, 0.0, 0, 0, ForecastGroupStatus.DRAFT);
    }
}
