package com.acme.finance.closeops.journal.journalforecast;

public final class SeasonalJournalForecasts {
    private SeasonalJournalForecasts() {}

    /** Starts a seasonal journal forecast in status requested. */
    public static SeasonalJournalForecast newSeasonalJournalForecast(String code, String label) {
        return new SeasonalJournalForecast(
                code,
                label,
                0.0,
                0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                SeasonalJournalForecastStatus.REQUESTED);
    }
}
