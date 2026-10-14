package com.acme.finance.closeops.elimination.rule;

import java.util.List;
import java.util.Optional;

/** Keeps elimination plans by code. */
public interface EliminationPlanStore {
    Optional<EliminationPlan> find(String code);

    void save(EliminationPlan item);

    boolean remove(String code);

    List<EliminationPlan> list();
}
