package com.acme.finance.investor.allocation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps allocation milestones by code. */
public interface AllocationMilestoneStore {
    Optional<AllocationMilestone> find(String code);

    void save(AllocationMilestone item);

    boolean remove(String code);

    List<AllocationMilestone> list();
}
