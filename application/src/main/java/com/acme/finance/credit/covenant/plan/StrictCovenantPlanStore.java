package com.acme.finance.credit.covenant.plan;

import java.util.List;
import java.util.Optional;

/** Keeps strict covenant plans by code. */
public interface StrictCovenantPlanStore {
    Optional<StrictCovenantPlan> find(String code);

    void save(StrictCovenantPlan item);

    boolean remove(String code);

    List<StrictCovenantPlan> list();
}
