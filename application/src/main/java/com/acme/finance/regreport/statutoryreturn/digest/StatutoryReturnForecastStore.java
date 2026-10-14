package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return forecasts by code. */
public interface StatutoryReturnForecastStore {
    Optional<StatutoryReturnForecast> find(String code);

    void save(StatutoryReturnForecast item);

    boolean remove(String code);

    List<StatutoryReturnForecast> list();
}
