package com.acme.finance.cashmgmt.forecast.segment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast estimates by code. */
public interface ForecastEstimateStore {
    Optional<ForecastEstimate> find(String code);

    void save(ForecastEstimate item);

    boolean remove(String code);

    List<ForecastEstimate> list();
}
