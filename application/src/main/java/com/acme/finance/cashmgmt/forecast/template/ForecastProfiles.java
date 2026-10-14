package com.acme.finance.cashmgmt.forecast.template;

public final class ForecastProfiles {
    private ForecastProfiles() {}

    /** Starts a forecast profile in status open. */
    public static ForecastProfile newForecastProfile(String code, String label) {
        return new ForecastProfile(code, label, "", "", "", 0.0, 0.0, 0.0, 0.0, ForecastProfileStatus.OPEN);
    }
}
