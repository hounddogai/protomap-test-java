package com.acme.finance.cashmgmt.forecast.draft;

public final class ForecastDrafts {
    private ForecastDrafts() {}

    /** Starts a forecast draft in status draft. */
    public static ForecastDraft newForecastDraft(String code, String label) {
        return new ForecastDraft(code, label, "", 0.0, "", ForecastDraftStatus.DRAFT);
    }
}
