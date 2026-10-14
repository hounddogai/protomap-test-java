package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal headcount plan forecasts by code. */
public interface SeasonalHeadcountPlanForecastStore {
    Optional<SeasonalHeadcountPlanForecast> find(String code);

    void save(SeasonalHeadcountPlanForecast item);

    boolean remove(String code);

    List<SeasonalHeadcountPlanForecast> list();
}
