package com.acme.finance.fpna.planversion.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps plan version rollups by code. */
public interface PlanVersionRollupStore {
    Optional<PlanVersionRollup> find(String code);

    void save(PlanVersionRollup item);

    boolean remove(String code);

    List<PlanVersionRollup> list();
}
