package com.acme.finance.fpna.planversion.tier;

import java.util.List;
import java.util.Optional;

/** Keeps plan version milestones by code. */
public interface PlanVersionMilestoneStore {
    Optional<PlanVersionMilestone> find(String code);

    void save(PlanVersionMilestone item);

    boolean remove(String code);

    List<PlanVersionMilestone> list();
}
