package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan forecasts by code. */
public interface HeadcountPlanForecastStore {
    Optional<HeadcountPlanForecast> find(String code);

    void save(HeadcountPlanForecast item);

    boolean remove(String code);

    List<HeadcountPlanForecast> list();
}
