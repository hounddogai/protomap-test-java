package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast entries by code. */
public interface ForecastEntryStore {
    Optional<ForecastEntry> find(String code);

    void save(ForecastEntry item);

    boolean remove(String code);

    List<ForecastEntry> list();
}
