package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive forecast rules by code. */
public interface AdaptiveForecastRuleStore {
    Optional<AdaptiveForecastRule> find(String code);

    void save(AdaptiveForecastRule item);

    boolean remove(String code);

    List<AdaptiveForecastRule> list();
}
