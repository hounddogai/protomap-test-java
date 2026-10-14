package com.acme.finance.credit.covenant.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps covenant milestones by code. */
public interface CovenantMilestoneStore {
    Optional<CovenantMilestone> find(String code);

    void save(CovenantMilestone item);

    boolean remove(String code);

    List<CovenantMilestone> list();
}
