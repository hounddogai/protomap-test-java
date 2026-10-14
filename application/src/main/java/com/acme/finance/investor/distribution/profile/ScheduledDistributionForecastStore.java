package com.acme.finance.investor.distribution.profile;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled distribution forecasts by code. */
public interface ScheduledDistributionForecastStore {
    Optional<ScheduledDistributionForecast> find(String code);

    void save(ScheduledDistributionForecast item);

    boolean remove(String code);

    List<ScheduledDistributionForecast> list();
}
