package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps global pool milestones by code. */
public interface GlobalPoolMilestoneStore {
    Optional<GlobalPoolMilestone> find(String code);

    void save(GlobalPoolMilestone item);

    boolean remove(String code);

    List<GlobalPoolMilestone> list();
}
