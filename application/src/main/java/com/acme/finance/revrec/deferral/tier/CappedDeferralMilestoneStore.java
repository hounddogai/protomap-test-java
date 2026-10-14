package com.acme.finance.revrec.deferral.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capped deferral milestones by code. */
public interface CappedDeferralMilestoneStore {
    Optional<CappedDeferralMilestone> find(String code);

    void save(CappedDeferralMilestone item);

    boolean remove(String code);

    List<CappedDeferralMilestone> list();
}
