package com.acme.finance.fpna.planversion.preference;

import java.util.List;
import java.util.Optional;

/** Keeps strict plan version thresholds by code. */
public interface StrictPlanVersionThresholdStore {
    Optional<StrictPlanVersionThreshold> find(String code);

    void save(StrictPlanVersionThreshold item);

    boolean remove(String code);

    List<StrictPlanVersionThreshold> list();
}
