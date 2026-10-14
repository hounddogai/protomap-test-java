package com.acme.finance.leasing.renewal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps manual renewal forecasts by code. */
public interface ManualRenewalForecastStore {
    Optional<ManualRenewalForecast> find(String code);

    void save(ManualRenewalForecast item);

    boolean remove(String code);

    List<ManualRenewalForecast> list();
}
