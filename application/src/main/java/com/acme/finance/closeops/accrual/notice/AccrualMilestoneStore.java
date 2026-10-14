package com.acme.finance.closeops.accrual.notice;

import java.util.List;
import java.util.Optional;

/** Keeps accrual milestones by code. */
public interface AccrualMilestoneStore {
    Optional<AccrualMilestone> find(String code);

    void save(AccrualMilestone item);

    boolean remove(String code);

    List<AccrualMilestone> list();
}
