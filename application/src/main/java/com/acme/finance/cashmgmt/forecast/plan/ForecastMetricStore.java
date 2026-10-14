package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;
import java.util.Optional;

/** Keeps forecast metrics by code. */
public interface ForecastMetricStore {
    Optional<ForecastMetric> find(String code);

    void save(ForecastMetric item);

    boolean remove(String code);

    List<ForecastMetric> list();
}
