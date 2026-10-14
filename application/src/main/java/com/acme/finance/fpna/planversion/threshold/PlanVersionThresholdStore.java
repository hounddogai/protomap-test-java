package com.acme.finance.fpna.planversion.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps plan version thresholds by code. */
public interface PlanVersionThresholdStore {
    Optional<PlanVersionThreshold> find(String code);

    void save(PlanVersionThreshold item);

    boolean remove(String code);

    List<PlanVersionThreshold> list();
}
