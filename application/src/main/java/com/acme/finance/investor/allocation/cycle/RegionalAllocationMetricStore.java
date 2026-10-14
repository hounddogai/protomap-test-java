package com.acme.finance.investor.allocation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps regional allocation metrics by code. */
public interface RegionalAllocationMetricStore {
    Optional<RegionalAllocationMetric> find(String code);

    void save(RegionalAllocationMetric item);

    boolean remove(String code);

    List<RegionalAllocationMetric> list();
}
