package com.acme.finance.closeops.elimination.notice;

import java.util.List;
import java.util.Optional;

/** Keeps elimination forecasts by code. */
public interface EliminationForecastStore {
    Optional<EliminationForecast> find(String code);

    void save(EliminationForecast item);

    boolean remove(String code);

    List<EliminationForecast> list();
}
