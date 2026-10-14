package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps rolling limit breach milestones by code. */
public interface RollingLimitBreachMilestoneStore {
    Optional<RollingLimitBreachMilestone> find(String code);

    void save(RollingLimitBreachMilestone item);

    boolean remove(String code);

    List<RollingLimitBreachMilestone> list();
}
