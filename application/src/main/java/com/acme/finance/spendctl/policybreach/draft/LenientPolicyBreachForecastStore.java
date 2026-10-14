package com.acme.finance.spendctl.policybreach.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient policy breach forecasts by code. */
public interface LenientPolicyBreachForecastStore {
    Optional<LenientPolicyBreachForecast> find(String code);

    void save(LenientPolicyBreachForecast item);

    boolean remove(String code);

    List<LenientPolicyBreachForecast> list();
}
