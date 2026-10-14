package com.acme.finance.spendctl.policybreach.plan;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach plans by code. */
public interface PolicyBreachPlanStore {
    Optional<PolicyBreachPlan> find(String code);

    void save(PolicyBreachPlan item);

    boolean remove(String code);

    List<PolicyBreachPlan> list();
}
