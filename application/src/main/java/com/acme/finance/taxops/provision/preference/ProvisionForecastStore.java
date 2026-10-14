package com.acme.finance.taxops.provision.preference;

import java.util.List;
import java.util.Optional;

/** Keeps provision forecasts by code. */
public interface ProvisionForecastStore {
    Optional<ProvisionForecast> find(String code);

    void save(ProvisionForecast item);

    boolean remove(String code);

    List<ProvisionForecast> list();
}
