package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal policy breach forecasts by code. */
public interface SeasonalPolicyBreachForecastStore {
    Optional<SeasonalPolicyBreachForecast> find(String code);

    void save(SeasonalPolicyBreachForecast item);

    boolean remove(String code);

    List<SeasonalPolicyBreachForecast> list();
}
