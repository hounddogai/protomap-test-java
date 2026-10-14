package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;
import java.util.Optional;

/** Keeps strict variance thresholds by code. */
public interface StrictVarianceThresholdStore {
    Optional<StrictVarianceThreshold> find(String code);

    void save(StrictVarianceThreshold item);

    boolean remove(String code);

    List<StrictVarianceThreshold> list();
}
