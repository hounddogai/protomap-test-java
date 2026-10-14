package com.acme.finance.revrec.deferral.summary;

import java.util.List;
import java.util.Optional;

/** Keeps deferral milestones by code. */
public interface DeferralMilestoneStore {
    Optional<DeferralMilestone> find(String code);

    void save(DeferralMilestone item);

    boolean remove(String code);

    List<DeferralMilestone> list();
}
