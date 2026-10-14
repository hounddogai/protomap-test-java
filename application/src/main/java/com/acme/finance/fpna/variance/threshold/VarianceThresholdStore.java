package com.acme.finance.fpna.variance.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps variance thresholds by code. */
public interface VarianceThresholdStore {
    Optional<VarianceThreshold> find(String code);

    void save(VarianceThreshold item);

    boolean remove(String code);

    List<VarianceThreshold> list();
}
