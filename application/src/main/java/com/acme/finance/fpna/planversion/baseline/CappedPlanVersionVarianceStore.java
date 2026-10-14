package com.acme.finance.fpna.planversion.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps capped plan version variances by code. */
public interface CappedPlanVersionVarianceStore {
    Optional<CappedPlanVersionVariance> find(String code);

    void save(CappedPlanVersionVariance item);

    boolean remove(String code);

    List<CappedPlanVersionVariance> list();
}
