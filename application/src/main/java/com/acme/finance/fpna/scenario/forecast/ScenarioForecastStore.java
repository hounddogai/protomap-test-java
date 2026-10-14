package com.acme.finance.fpna.scenario.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps scenario forecasts by code. */
public interface ScenarioForecastStore {
    Optional<ScenarioForecast> find(String code);

    void save(ScenarioForecast item);

    boolean remove(String code);

    List<ScenarioForecast> list();
}
