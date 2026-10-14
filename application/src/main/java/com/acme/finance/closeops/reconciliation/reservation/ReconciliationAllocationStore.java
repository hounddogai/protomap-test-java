package com.acme.finance.closeops.reconciliation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation allocations by code. */
public interface ReconciliationAllocationStore {
    Optional<ReconciliationAllocation> find(String code);

    void save(ReconciliationAllocation item);

    boolean remove(String code);

    List<ReconciliationAllocation> list();
}
