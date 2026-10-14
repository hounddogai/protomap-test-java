package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach forecasts by code. */
public interface LimitBreachForecastStore {
    Optional<LimitBreachForecast> find(String code);

    void save(LimitBreachForecast item);

    boolean remove(String code);

    List<LimitBreachForecast> list();
}
