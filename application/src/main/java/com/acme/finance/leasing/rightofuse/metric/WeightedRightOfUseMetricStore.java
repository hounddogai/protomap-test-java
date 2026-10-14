package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;
import java.util.Optional;

/** Keeps weighted right of use metrics by code. */
public interface WeightedRightOfUseMetricStore {
    Optional<WeightedRightOfUseMetric> find(String code);

    void save(WeightedRightOfUseMetric item);

    boolean remove(String code);

    List<WeightedRightOfUseMetric> list();
}
