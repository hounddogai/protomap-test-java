package com.acme.finance.regreport.filing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps rolling filing metrics by code. */
public interface RollingFilingMetricStore {
    Optional<RollingFilingMetric> find(String code);

    void save(RollingFilingMetric item);

    boolean remove(String code);

    List<RollingFilingMetric> list();
}
