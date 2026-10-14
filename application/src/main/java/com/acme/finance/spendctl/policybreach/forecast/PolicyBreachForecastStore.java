package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach forecasts by code. */
public interface PolicyBreachForecastStore {
    Optional<PolicyBreachForecast> find(String code);

    void save(PolicyBreachForecast item);

    boolean remove(String code);

    List<PolicyBreachForecast> list();
}
