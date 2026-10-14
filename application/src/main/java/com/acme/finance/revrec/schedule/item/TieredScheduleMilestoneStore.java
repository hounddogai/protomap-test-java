package com.acme.finance.revrec.schedule.item;

import java.util.List;
import java.util.Optional;

/** Keeps tiered schedule milestones by code. */
public interface TieredScheduleMilestoneStore {
    Optional<TieredScheduleMilestone> find(String code);

    void save(TieredScheduleMilestone item);

    boolean remove(String code);

    List<TieredScheduleMilestone> list();
}
