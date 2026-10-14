package com.acme.finance.credit.covenant.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy covenant forecasts by code. */
public interface LegacyCovenantForecastStore {
    Optional<LegacyCovenantForecast> find(String code);

    void save(LegacyCovenantForecast item);

    boolean remove(String code);

    List<LegacyCovenantForecast> list();
}
