package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps pending forecast estimates by code. */
public interface PendingForecastEstimateStore {
    Optional<PendingForecastEstimate> find(String code);

    void save(PendingForecastEstimate item);

    boolean remove(String code);

    List<PendingForecastEstimate> list();
}
