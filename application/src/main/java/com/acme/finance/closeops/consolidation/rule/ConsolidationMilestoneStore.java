package com.acme.finance.closeops.consolidation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation milestones by code. */
public interface ConsolidationMilestoneStore {
    Optional<ConsolidationMilestone> find(String code);

    void save(ConsolidationMilestone item);

    boolean remove(String code);

    List<ConsolidationMilestone> list();
}
