package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class ManualForecastDrafts {
    private ManualForecastDrafts() {}

    /** Starts a manual forecast draft in status proposed. */
    public static ManualForecastDraft newManualForecastDraft(String code, String name) {
        return new ManualForecastDraft(code, name, "", "", 0, 0.0, "", false, ManualForecastDraftStatus.PROPOSED);
    }
}
