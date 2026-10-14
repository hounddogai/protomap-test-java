package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation segments by code. */
public interface ReconciliationSegmentStore {
    Optional<ReconciliationSegment> find(String code);

    void save(ReconciliationSegment item);

    boolean remove(String code);

    List<ReconciliationSegment> list();
}
