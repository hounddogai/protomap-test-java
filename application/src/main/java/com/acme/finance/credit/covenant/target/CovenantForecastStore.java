package com.acme.finance.credit.covenant.target;

import java.util.List;
import java.util.Optional;

/** Keeps covenant forecasts by code. */
public interface CovenantForecastStore {
    Optional<CovenantForecast> find(String code);

    void save(CovenantForecast item);

    boolean remove(String code);

    List<CovenantForecast> list();
}
