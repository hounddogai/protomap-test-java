package com.acme.finance.leasing.lease.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps global lease milestones by code. */
public interface GlobalLeaseMilestoneStore {
    Optional<GlobalLeaseMilestone> find(String code);

    void save(GlobalLeaseMilestone item);

    boolean remove(String code);

    List<GlobalLeaseMilestone> list();
}
