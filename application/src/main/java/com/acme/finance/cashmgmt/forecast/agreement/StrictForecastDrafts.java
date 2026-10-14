package com.acme.finance.cashmgmt.forecast.agreement;

public final class StrictForecastDrafts {
    private StrictForecastDrafts() {}

    /** Starts a strict forecast draft in status idle. */
    public static StrictForecastDraft newStrictForecastDraft(String code, String name) {
        return new StrictForecastDraft(code, name, 0, "", "", 0.0, 0.0, StrictForecastDraftStatus.IDLE);
    }
}
