package com.acme.finance.closeops.reconciliation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation milestones by code. */
public interface ReconciliationMilestoneStore {
    Optional<ReconciliationMilestone> find(String code);

    void save(ReconciliationMilestone item);

    boolean remove(String code);

    List<ReconciliationMilestone> list();
}
