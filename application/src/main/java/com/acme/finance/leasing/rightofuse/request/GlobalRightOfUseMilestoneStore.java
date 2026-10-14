package com.acme.finance.leasing.rightofuse.request;

import java.util.List;
import java.util.Optional;

/** Keeps global right of use milestones by code. */
public interface GlobalRightOfUseMilestoneStore {
    Optional<GlobalRightOfUseMilestone> find(String code);

    void save(GlobalRightOfUseMilestone item);

    boolean remove(String code);

    List<GlobalRightOfUseMilestone> list();
}
