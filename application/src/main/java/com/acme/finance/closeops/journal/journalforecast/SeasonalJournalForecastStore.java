package com.acme.finance.closeops.journal.journalforecast;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal journal forecasts by code. */
public interface SeasonalJournalForecastStore {
    Optional<SeasonalJournalForecast> find(String code);

    void save(SeasonalJournalForecast item);

    boolean remove(String code);

    List<SeasonalJournalForecast> list();
}
