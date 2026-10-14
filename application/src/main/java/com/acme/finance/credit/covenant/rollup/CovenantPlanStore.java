package com.acme.finance.credit.covenant.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps covenant plans by code. */
public interface CovenantPlanStore {
    Optional<CovenantPlan> find(String code);

    void save(CovenantPlan item);

    boolean remove(String code);

    List<CovenantPlan> list();
}
