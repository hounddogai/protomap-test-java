package com.acme.finance.fpna.planversion.preference;

import java.util.List;
import java.util.Optional;

/** Keeps plan version rules by code. */
public interface PlanVersionRuleStore {
    Optional<PlanVersionRule> find(String code);

    void save(PlanVersionRule item);

    boolean remove(String code);

    List<PlanVersionRule> list();
}
