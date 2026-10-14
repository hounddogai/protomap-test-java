package com.acme.finance.fpna.driver.plan;

import java.util.List;
import java.util.Optional;

/** Keeps tiered driver forecasts by code. */
public interface TieredDriverForecastStore {
    Optional<TieredDriverForecast> find(String code);

    void save(TieredDriverForecast item);

    boolean remove(String code);

    List<TieredDriverForecast> list();
}
