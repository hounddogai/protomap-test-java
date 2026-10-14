package com.acme.finance.investor.distribution.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps distribution metrics by code. */
public interface DistributionMetricStore {
    Optional<DistributionMetric> find(String code);

    void save(DistributionMetric item);

    boolean remove(String code);

    List<DistributionMetric> list();
}
