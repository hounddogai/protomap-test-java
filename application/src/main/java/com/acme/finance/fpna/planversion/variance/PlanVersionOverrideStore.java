package com.acme.finance.fpna.planversion.variance;

import java.util.List;
import java.util.Optional;

/** Keeps plan version overrides by code. */
public interface PlanVersionOverrideStore {
    Optional<PlanVersionOverride> find(String code);

    void save(PlanVersionOverride item);

    boolean remove(String code);

    List<PlanVersionOverride> list();
}
