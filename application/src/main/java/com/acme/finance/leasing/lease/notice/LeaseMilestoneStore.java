package com.acme.finance.leasing.lease.notice;

import java.util.List;
import java.util.Optional;

/** Keeps lease milestones by code. */
public interface LeaseMilestoneStore {
    Optional<LeaseMilestone> find(String code);

    void save(LeaseMilestone item);

    boolean remove(String code);

    List<LeaseMilestone> list();
}
