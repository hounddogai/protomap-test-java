package com.acme.finance.fpna.planversion.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps plan version variances by code. */
public interface PlanVersionVarianceStore {
    Optional<PlanVersionVariance> find(String code);

    void save(PlanVersionVariance item);

    boolean remove(String code);

    List<PlanVersionVariance> list();
}
