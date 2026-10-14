package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan milestones by code. */
public interface HeadcountPlanMilestoneStore {
    Optional<HeadcountPlanMilestone> find(String code);

    void save(HeadcountPlanMilestone item);

    boolean remove(String code);

    List<HeadcountPlanMilestone> list();
}
