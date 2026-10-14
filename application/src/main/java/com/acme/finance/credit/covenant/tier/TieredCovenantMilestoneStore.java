package com.acme.finance.credit.covenant.tier;

import java.util.List;
import java.util.Optional;

/** Keeps tiered covenant milestones by code. */
public interface TieredCovenantMilestoneStore {
    Optional<TieredCovenantMilestone> find(String code);

    void save(TieredCovenantMilestone item);

    boolean remove(String code);

    List<TieredCovenantMilestone> list();
}
