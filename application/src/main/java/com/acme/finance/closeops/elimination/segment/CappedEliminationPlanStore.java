package com.acme.finance.closeops.elimination.segment;

import java.util.List;
import java.util.Optional;

/** Keeps capped elimination plans by code. */
public interface CappedEliminationPlanStore {
    Optional<CappedEliminationPlan> find(String code);

    void save(CappedEliminationPlan item);

    boolean remove(String code);

    List<CappedEliminationPlan> list();
}
