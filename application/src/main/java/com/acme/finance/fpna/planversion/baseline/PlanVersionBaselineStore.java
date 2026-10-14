package com.acme.finance.fpna.planversion.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps plan version baselines by code. */
public interface PlanVersionBaselineStore {
    Optional<PlanVersionBaseline> find(String code);

    void save(PlanVersionBaseline item);

    boolean remove(String code);

    List<PlanVersionBaseline> list();
}
