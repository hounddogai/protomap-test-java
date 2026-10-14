package com.acme.finance.closeops.journal.journalforecast;

import java.util.List;

/** A rule a seasonal journal forecast must pass. Check returns its problems, or none. */
public interface SeasonalJournalForecastRule {
    List<String> check(SeasonalJournalForecast item);
}
