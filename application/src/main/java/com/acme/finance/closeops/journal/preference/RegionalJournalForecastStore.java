package com.acme.finance.closeops.journal.preference;

import java.util.List;
import java.util.Optional;

/** Keeps regional journal forecasts by code. */
public interface RegionalJournalForecastStore {
    Optional<RegionalJournalForecast> find(String code);

    void save(RegionalJournalForecast item);

    boolean remove(String code);

    List<RegionalJournalForecast> list();
}
