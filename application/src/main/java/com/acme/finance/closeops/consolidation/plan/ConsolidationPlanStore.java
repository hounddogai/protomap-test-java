package com.acme.finance.closeops.consolidation.plan;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation plans by code. */
public interface ConsolidationPlanStore {
    Optional<ConsolidationPlan> find(String code);

    void save(ConsolidationPlan item);

    boolean remove(String code);

    List<ConsolidationPlan> list();
}
