package com.acme.finance.closeops.journal.metric;

import java.util.List;
import java.util.Optional;

/** Keeps journal forecasts by code. */
public interface JournalForecastStore {
    Optional<JournalForecast> find(String code);

    void save(JournalForecast item);

    boolean remove(String code);

    List<JournalForecast> list();
}
