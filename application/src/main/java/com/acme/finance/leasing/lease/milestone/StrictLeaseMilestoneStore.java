package com.acme.finance.leasing.lease.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps strict lease milestones by code. */
public interface StrictLeaseMilestoneStore {
    Optional<StrictLeaseMilestone> find(String code);

    void save(StrictLeaseMilestone item);

    boolean remove(String code);

    List<StrictLeaseMilestone> list();
}
