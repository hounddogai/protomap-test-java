package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.List;
import java.util.Optional;

/** Keeps default schedule milestones by code. */
public interface DefaultScheduleMilestoneStore {
    Optional<DefaultScheduleMilestone> find(String code);

    void save(DefaultScheduleMilestone item);

    boolean remove(String code);

    List<DefaultScheduleMilestone> list();
}
