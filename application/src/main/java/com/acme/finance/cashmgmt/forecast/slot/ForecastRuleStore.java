package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;
import java.util.Optional;

/** Keeps forecast rules by code. */
public interface ForecastRuleStore {
    Optional<ForecastRule> find(String code);

    void save(ForecastRule item);

    boolean remove(String code);

    List<ForecastRule> list();
}
