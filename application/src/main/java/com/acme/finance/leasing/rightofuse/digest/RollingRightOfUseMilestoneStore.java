package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;
import java.util.Optional;

/** Keeps rolling right of use milestones by code. */
public interface RollingRightOfUseMilestoneStore {
    Optional<RollingRightOfUseMilestone> find(String code);

    void save(RollingRightOfUseMilestone item);

    boolean remove(String code);

    List<RollingRightOfUseMilestone> list();
}
