package com.acme.finance.cashmgmt.pool.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps pool milestones by code. */
public interface PoolMilestoneStore {
    Optional<PoolMilestone> find(String code);

    void save(PoolMilestone item);

    boolean remove(String code);

    List<PoolMilestone> list();
}
