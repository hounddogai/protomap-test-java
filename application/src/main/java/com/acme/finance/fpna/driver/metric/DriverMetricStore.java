package com.acme.finance.fpna.driver.metric;

import java.util.List;
import java.util.Optional;

/** Keeps driver metrics by code. */
public interface DriverMetricStore {
    Optional<DriverMetric> find(String code);

    void save(DriverMetric item);

    boolean remove(String code);

    List<DriverMetric> list();
}
