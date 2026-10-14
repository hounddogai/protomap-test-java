package com.acme.finance.revrec.schedule.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps schedule milestones by code. */
public interface ScheduleMilestoneStore {
    Optional<ScheduleMilestone> find(String code);

    void save(ScheduleMilestone item);

    boolean remove(String code);

    List<ScheduleMilestone> list();
}
