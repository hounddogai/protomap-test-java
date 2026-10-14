package com.acme.finance.fpna.variance.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps primary variance thresholds by code. */
public interface PrimaryVarianceThresholdStore {
    Optional<PrimaryVarianceThreshold> find(String code);

    void save(PrimaryVarianceThreshold item);

    boolean remove(String code);

    List<PrimaryVarianceThreshold> list();
}
