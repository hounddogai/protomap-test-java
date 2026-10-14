package com.acme.finance.fpna.driver.window;

import java.util.List;
import java.util.Optional;

/** Keeps manual driver metrics by code. */
public interface ManualDriverMetricStore {
    Optional<ManualDriverMetric> find(String code);

    void save(ManualDriverMetric item);

    boolean remove(String code);

    List<ManualDriverMetric> list();
}
