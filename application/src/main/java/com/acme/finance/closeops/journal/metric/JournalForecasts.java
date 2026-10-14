package com.acme.finance.closeops.journal.metric;

public final class JournalForecasts {
    private JournalForecasts() {}

    /** Starts a journal forecast in status planned. */
    public static JournalForecast newJournalForecast(String code, String name) {
        return new JournalForecast(code, name, "", false, 0, 0, JournalForecastStatus.PLANNED);
    }
}
