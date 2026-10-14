package com.acme.finance.taxops.filing.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps filing forecasts by code. */
public interface FilingForecastStore {
    Optional<FilingForecast> find(String code);

    void save(FilingForecast item);

    boolean remove(String code);

    List<FilingForecast> list();
}
