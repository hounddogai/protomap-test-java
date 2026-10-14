package com.acme.finance.closeops.journal.preference;

public final class RegionalJournalForecasts {
    private RegionalJournalForecasts() {}

    /** Starts a regional journal forecast in status idle. */
    public static RegionalJournalForecast newRegionalJournalForecast(String code, String title) {
        return new RegionalJournalForecast(code, title, 0, 0, 0, "", RegionalJournalForecastStatus.IDLE);
    }
}
