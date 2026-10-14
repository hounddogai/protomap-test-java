package com.acme.finance.leasing.renewal.entry;

import java.util.List;
import java.util.Optional;

/** Keeps renewal forecasts by code. */
public interface RenewalForecastStore {
    Optional<RenewalForecast> find(String code);

    void save(RenewalForecast item);

    boolean remove(String code);

    List<RenewalForecast> list();
}
