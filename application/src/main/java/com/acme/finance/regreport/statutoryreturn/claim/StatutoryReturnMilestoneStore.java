package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return milestones by code. */
public interface StatutoryReturnMilestoneStore {
    Optional<StatutoryReturnMilestone> find(String code);

    void save(StatutoryReturnMilestone item);

    boolean remove(String code);

    List<StatutoryReturnMilestone> list();
}
