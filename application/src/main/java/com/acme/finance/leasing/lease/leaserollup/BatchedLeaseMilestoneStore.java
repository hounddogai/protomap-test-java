package com.acme.finance.leasing.lease.leaserollup;

import java.util.List;
import java.util.Optional;

/** Keeps batched lease milestones by code. */
public interface BatchedLeaseMilestoneStore {
    Optional<BatchedLeaseMilestone> find(String code);

    void save(BatchedLeaseMilestone item);

    boolean remove(String code);

    List<BatchedLeaseMilestone> list();
}
