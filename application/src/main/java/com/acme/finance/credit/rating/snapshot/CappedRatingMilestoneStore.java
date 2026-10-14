package com.acme.finance.credit.rating.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps capped rating milestones by code. */
public interface CappedRatingMilestoneStore {
    Optional<CappedRatingMilestone> find(String code);

    void save(CappedRatingMilestone item);

    boolean remove(String code);

    List<CappedRatingMilestone> list();
}
