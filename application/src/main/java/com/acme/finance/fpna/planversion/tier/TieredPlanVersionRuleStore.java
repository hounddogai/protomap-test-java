package com.acme.finance.fpna.planversion.tier;

import java.util.List;
import java.util.Optional;

/** Keeps tiered plan version rules by code. */
public interface TieredPlanVersionRuleStore {
    Optional<TieredPlanVersionRule> find(String code);

    void save(TieredPlanVersionRule item);

    boolean remove(String code);

    List<TieredPlanVersionRule> list();
}
