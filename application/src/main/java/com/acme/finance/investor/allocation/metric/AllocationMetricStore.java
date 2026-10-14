package com.acme.finance.investor.allocation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps allocation metrics by code. */
public interface AllocationMetricStore {
    Optional<AllocationMetric> find(String code);

    void save(AllocationMetric item);

    boolean remove(String code);

    List<AllocationMetric> list();
}
