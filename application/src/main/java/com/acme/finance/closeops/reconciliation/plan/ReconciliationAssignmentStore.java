package com.acme.finance.closeops.reconciliation.plan;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation assignments by code. */
public interface ReconciliationAssignmentStore {
    Optional<ReconciliationAssignment> find(String code);

    void save(ReconciliationAssignment item);

    boolean remove(String code);

    List<ReconciliationAssignment> list();
}
