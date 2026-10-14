package com.acme.finance.fpna.driver.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps global driver milestones by code. */
public interface GlobalDriverMilestoneStore {
    Optional<GlobalDriverMilestone> find(String code);

    void save(GlobalDriverMilestone item);

    boolean remove(String code);

    List<GlobalDriverMilestone> list();
}
