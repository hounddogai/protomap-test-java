package com.acme.finance.investor.distribution.policy;

import java.util.List;
import java.util.Optional;

/** Keeps regional distribution forecasts by code. */
public interface RegionalDistributionForecastStore {
    Optional<RegionalDistributionForecast> find(String code);

    void save(RegionalDistributionForecast item);

    boolean remove(String code);

    List<RegionalDistributionForecast> list();
}
