package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps tiered remeasurement metrics by code. */
public interface TieredRemeasurementMetricStore {
    Optional<TieredRemeasurementMetric> find(String code);

    void save(TieredRemeasurementMetric item);

    boolean remove(String code);

    List<TieredRemeasurementMetric> list();
}
