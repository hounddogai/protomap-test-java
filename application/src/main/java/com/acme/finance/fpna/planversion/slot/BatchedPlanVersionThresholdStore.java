package com.acme.finance.fpna.planversion.slot;

import java.util.List;
import java.util.Optional;

/** Keeps batched plan version thresholds by code. */
public interface BatchedPlanVersionThresholdStore {
    Optional<BatchedPlanVersionThreshold> find(String code);

    void save(BatchedPlanVersionThreshold item);

    boolean remove(String code);

    List<BatchedPlanVersionThreshold> list();
}
