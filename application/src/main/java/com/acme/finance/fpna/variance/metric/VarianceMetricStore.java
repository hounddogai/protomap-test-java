package com.acme.finance.fpna.variance.metric;

import java.util.List;
import java.util.Optional;

/** Keeps variance metrics by code. */
public interface VarianceMetricStore {
    Optional<VarianceMetric> find(String code);

    void save(VarianceMetric item);

    boolean remove(String code);

    List<VarianceMetric> list();
}
