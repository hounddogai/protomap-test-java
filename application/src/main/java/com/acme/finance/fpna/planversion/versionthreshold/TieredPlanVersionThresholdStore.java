package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps tiered plan version thresholds by code. */
public interface TieredPlanVersionThresholdStore {
    Optional<TieredPlanVersionThreshold> find(String code);

    void save(TieredPlanVersionThreshold item);

    boolean remove(String code);

    List<TieredPlanVersionThreshold> list();
}
