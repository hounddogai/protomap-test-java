package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach milestones by code. */
public interface PolicyBreachMilestoneStore {
    Optional<PolicyBreachMilestone> find(String code);

    void save(PolicyBreachMilestone item);

    boolean remove(String code);

    List<PolicyBreachMilestone> list();
}
