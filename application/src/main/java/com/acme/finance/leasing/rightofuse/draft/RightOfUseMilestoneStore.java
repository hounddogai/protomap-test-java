package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;
import java.util.Optional;

/** Keeps right of use milestones by code. */
public interface RightOfUseMilestoneStore {
    Optional<RightOfUseMilestone> find(String code);

    void save(RightOfUseMilestone item);

    boolean remove(String code);

    List<RightOfUseMilestone> list();
}
