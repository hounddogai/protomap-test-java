package com.acme.finance.cashmgmt.forecast.manifest;

public final class RollingForecastDrafts {
    private RollingForecastDrafts() {}

    /** Starts a rolling forecast draft in status new. */
    public static RollingForecastDraft newRollingForecastDraft(String code, String title) {
        return new RollingForecastDraft(code, title, "", "", "", 0.0, 0, 0, "", RollingForecastDraftStatus.NEW);
    }
}
