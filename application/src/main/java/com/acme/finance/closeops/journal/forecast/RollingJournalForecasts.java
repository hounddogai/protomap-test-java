package com.acme.finance.closeops.journal.forecast;

public final class RollingJournalForecasts {
    private RollingJournalForecasts() {}

    /** Starts a rolling journal forecast in status created. */
    public static RollingJournalForecast newRollingJournalForecast(String code, String name) {
        return new RollingJournalForecast(
                code,
                name,
                0,
                0,
                "",
                0.0,
                0.0,
                0.0,
                "",
                RollingJournalForecastStatus.CREATED);
    }
}
