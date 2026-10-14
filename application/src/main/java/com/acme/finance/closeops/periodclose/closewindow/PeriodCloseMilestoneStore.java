package com.acme.finance.closeops.periodclose.closewindow;

import java.util.List;
import java.util.Optional;

/** Keeps period close milestones by code. */
public interface PeriodCloseMilestoneStore {
    Optional<PeriodCloseMilestone> find(String code);

    void save(PeriodCloseMilestone item);

    boolean remove(String code);

    List<PeriodCloseMilestone> list();
}
