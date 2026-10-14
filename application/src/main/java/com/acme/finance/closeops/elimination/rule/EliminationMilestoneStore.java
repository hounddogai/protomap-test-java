package com.acme.finance.closeops.elimination.rule;

import java.util.List;
import java.util.Optional;

/** Keeps elimination milestones by code. */
public interface EliminationMilestoneStore {
    Optional<EliminationMilestone> find(String code);

    void save(EliminationMilestone item);

    boolean remove(String code);

    List<EliminationMilestone> list();
}
