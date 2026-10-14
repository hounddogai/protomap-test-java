package com.acme.finance.closeops.journal.journalmapping;

public final class TieredJournalForecasts {
    private TieredJournalForecasts() {}

    /** Starts a tiered journal forecast in status open. */
    public static TieredJournalForecast newTieredJournalForecast(String code, String label) {
        return new TieredJournalForecast(
                code,
                label,
                0.0,
                0.0,
                "",
                "",
                "",
                0.0,
                0,
                0,
                TieredJournalForecastStatus.OPEN);
    }
}
