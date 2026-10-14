package com.acme.finance.fpna.planversion.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps strict plan version rollups by code. */
public interface StrictPlanVersionRollupStore {
    Optional<StrictPlanVersionRollup> find(String code);

    void save(StrictPlanVersionRollup item);

    boolean remove(String code);

    List<StrictPlanVersionRollup> list();
}
