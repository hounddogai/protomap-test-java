package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled variance thresholds by code. */
public interface ScheduledVarianceThresholdStore {
    Optional<ScheduledVarianceThreshold> find(String code);

    void save(ScheduledVarianceThreshold item);

    boolean remove(String code);

    List<ScheduledVarianceThreshold> list();
}
