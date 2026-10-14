package com.acme.finance.investor.distribution.variance;

import java.util.List;
import java.util.Optional;

/** Keeps distribution forecasts by code. */
public interface DistributionForecastStore {
    Optional<DistributionForecast> find(String code);

    void save(DistributionForecast item);

    boolean remove(String code);

    List<DistributionForecast> list();
}
