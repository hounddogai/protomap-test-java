package com.acme.finance.closeops.journal.preference;

/** One step of the regional journal forecast calculation. */
public interface RegionalJournalForecastStep {
    String describe();

    double adjust(RegionalJournalForecast item, double value);
}
