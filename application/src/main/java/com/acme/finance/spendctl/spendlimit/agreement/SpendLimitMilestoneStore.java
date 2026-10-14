package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit milestones by code. */
public interface SpendLimitMilestoneStore {
    Optional<SpendLimitMilestone> find(String code);

    void save(SpendLimitMilestone item);

    boolean remove(String code);

    List<SpendLimitMilestone> list();
}
