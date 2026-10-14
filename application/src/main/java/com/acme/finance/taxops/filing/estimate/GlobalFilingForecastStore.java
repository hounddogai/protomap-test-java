package com.acme.finance.taxops.filing.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps global filing forecasts by code. */
public interface GlobalFilingForecastStore {
    Optional<GlobalFilingForecast> find(String code);

    void save(GlobalFilingForecast item);

    boolean remove(String code);

    List<GlobalFilingForecast> list();
}
