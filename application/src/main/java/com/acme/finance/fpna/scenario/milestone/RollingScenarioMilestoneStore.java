package com.acme.finance.fpna.scenario.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps rolling scenario milestones by code. */
public interface RollingScenarioMilestoneStore {
    Optional<RollingScenarioMilestone> find(String code);

    void save(RollingScenarioMilestone item);

    boolean remove(String code);

    List<RollingScenarioMilestone> list();
}
