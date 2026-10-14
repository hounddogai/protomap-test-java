package com.acme.finance.spendctl.policybreach.breachforecast;

import java.util.List;
import java.util.Optional;

/** Keeps default policy breach forecasts by code. */
public interface DefaultPolicyBreachForecastStore {
    Optional<DefaultPolicyBreachForecast> find(String code);

    void save(DefaultPolicyBreachForecast item);

    boolean remove(String code);

    List<DefaultPolicyBreachForecast> list();
}
