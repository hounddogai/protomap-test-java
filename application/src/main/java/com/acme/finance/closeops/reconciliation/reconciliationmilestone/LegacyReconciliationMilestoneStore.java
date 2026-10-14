package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps legacy reconciliation milestones by code. */
public interface LegacyReconciliationMilestoneStore {
    Optional<LegacyReconciliationMilestone> find(String code);

    void save(LegacyReconciliationMilestone item);

    boolean remove(String code);

    List<LegacyReconciliationMilestone> list();
}
