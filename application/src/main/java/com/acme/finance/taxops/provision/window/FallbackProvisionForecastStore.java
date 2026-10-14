package com.acme.finance.taxops.provision.window;

import java.util.List;
import java.util.Optional;

/** Keeps fallback provision forecasts by code. */
public interface FallbackProvisionForecastStore {
    Optional<FallbackProvisionForecast> find(String code);

    void save(FallbackProvisionForecast item);

    boolean remove(String code);

    List<FallbackProvisionForecast> list();
}
