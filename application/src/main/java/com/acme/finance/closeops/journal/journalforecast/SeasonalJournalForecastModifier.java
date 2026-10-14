package com.acme.finance.closeops.journal.journalforecast;

/** One step of the seasonal journal forecast calculation. */
public interface SeasonalJournalForecastModifier {
    String describe();

    double adjust(SeasonalJournalForecast item, double value);
}
