package com.acme.finance.cashmgmt.forecast.template;

public final class ScheduledForecastDrafts {
    private ScheduledForecastDrafts() {}

    /** Starts a scheduled forecast draft in status idle. */
    public static ScheduledForecastDraft newScheduledForecastDraft(String code, String name) {
        return new ScheduledForecastDraft(
                code,
                name,
                false,
                "",
                0.0,
                0.0,
                0,
                "",
                0.0,
                ScheduledForecastDraftStatus.IDLE);
    }
}
